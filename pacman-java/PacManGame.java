import core.engine.*;
import core.entity.*;
import core.entity.ghost.*;
import core.graph.Graph;
import core.graph.Node;
import core.map.GraphBuilder;
import core.map.TileMapLoader;
import core.state.*;
import ui.input.KeyboardController;
import ui.render.Renderer;
import ui.render.SpriteManager;
import utils.GameConfig;
import utils.MapConfig;
import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

/**
 * Main game panel that integrates all components.
 * This is the refactored version of the original PacMan class.
 */
public class PacManGame extends JPanel implements ActionListener {
    // Core systems
    private final TileMapLoader tileMapLoader;
    private final GraphBuilder graphBuilder;
    private final Graph graph;
    private final CollisionSystem collisionSystem;
    private final MovementSystem movementSystem;
    private final GameLoop gameLoop;
    
    // Entities
    private Pacman pacman;
    private final Set<Ghost> ghosts;
    private final Set<Entity> walls;
    private final Set<Entity> foods;
    
    // UI
    private final SpriteManager spriteManager;
    private final Renderer renderer;
    private final KeyboardController keyboardController;
    
    // Game state
    private GameState currentState;
    private final Timer gameTimer;
    
    public PacManGame() {
        setPreferredSize(new Dimension(MapConfig.BOARD_WIDTH, MapConfig.BOARD_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        
        // Initialize systems
        tileMapLoader = new TileMapLoader(TileMapLoader.getDefaultTileMap());
        graphBuilder = new GraphBuilder(tileMapLoader);
        graph = graphBuilder.buildGraph();
        collisionSystem = new CollisionSystem(tileMapLoader);
        movementSystem = new MovementSystem(collisionSystem);
        
        // Initialize sprite manager
        spriteManager = new SpriteManager();
        renderer = new Renderer(spriteManager);
        
        // Initialize collections
        ghosts = new HashSet<>();
        walls = new HashSet<>();
        foods = new HashSet<>();
        
        // Initialize game loop (entities will be set after map loading)
        gameLoop = new GameLoop(collisionSystem, movementSystem, graphBuilder);
        
        // Load map and create entities
        loadMap();
        
        // Set entities in game loop
        gameLoop.setEntities(pacman, ghosts, foods);
        
        // Initialize game timer (must be before lambda that uses it)
        gameTimer = new Timer(GameConfig.FRAME_DELAY_MS, this);
        
        // Initialize keyboard controller
        keyboardController = new KeyboardController(pacman);
        keyboardController.setOnGameRestart(() -> {
            gameLoop.resetGame();
            loadMap();
            gameLoop.setEntities(pacman, ghosts, foods);
            keyboardController.setGameOver(false);
            currentState = new PlayState(gameLoop);
            gameTimer.start();
        });
        addKeyListener(keyboardController);
        
        // Initialize game state
        currentState = new PlayState(gameLoop);
        
        // Start game timer
        gameTimer.start();
    }
    
    /**
     * Load the map and create all entities.
     */
    private void loadMap() {
        walls.clear();
        foods.clear();
        ghosts.clear();
        
        GhostFactory ghostFactory = new GhostFactory(graph, graphBuilder);
        
        // Get scatter target (top-left corner)
        Node scatterTarget = graph.getNode(1, 1);
        if (scatterTarget == null) {
            scatterTarget = graphBuilder.getNodeAt(graph, 1, 1);
        }
        
        Blinky blinky = null;
        
        for (int r = 0; r < tileMapLoader.getRowCount(); r++) {
            for (int c = 0; c < tileMapLoader.getColumnCount(); c++) {
                char tile = tileMapLoader.getTile(r, c);
                int x = c * MapConfig.TILE_SIZE;
                int y = r * MapConfig.TILE_SIZE;
                
                if (tile == MapConfig.TILE_WALL) {
                    walls.add(new Wall(x, y));
                } else if (tile == MapConfig.TILE_EMPTY) {
                    // Add food
                    int foodX = x + MapConfig.FOOD_OFFSET;
                    int foodY = y + MapConfig.FOOD_OFFSET;
                    foods.add(new Food(foodX, foodY));
                } else if (tile == MapConfig.TILE_PACMAN) {
                    pacman = new Pacman(x, y, MapConfig.TILE_SIZE, MapConfig.TILE_SIZE,
                                       spriteManager.getPacmanUpImage(),
                                       spriteManager.getPacmanDownImage(),
                                       spriteManager.getPacmanLeftImage(),
                                       spriteManager.getPacmanRightImage());
                    pacman.setDirection('R');
                } else if (tile == MapConfig.TILE_RED_GHOST) {
                    blinky = (Blinky) ghostFactory.createGhost(tile, c, r,
                                                               spriteManager.getRedGhostImage(),
                                                               spriteManager.getScaredGhostImage(),
                                                               scatterTarget);
                    ghosts.add(blinky);
                } else if (tile == MapConfig.TILE_PINK_GHOST) {
                    Ghost pinky = ghostFactory.createGhost(tile, c, r,
                                                          spriteManager.getPinkGhostImage(),
                                                          spriteManager.getScaredGhostImage(),
                                                          scatterTarget);
                    ghosts.add(pinky);
                } else if (tile == MapConfig.TILE_BLUE_GHOST) {
                    // Inky needs Blinky reference
                    if (blinky != null) {
                        Inky inky = new Inky(x, y, MapConfig.TILE_SIZE, MapConfig.TILE_SIZE,
                                            graph, graphBuilder,
                                            spriteManager.getBlueGhostImage(),
                                            spriteManager.getScaredGhostImage(),
                                            graph.getNode(c, r),
                                            scatterTarget,
                                            blinky);
                        ghosts.add(inky);
                    } else {
                        // Create without Blinky reference (will be set later)
                        Ghost inky = ghostFactory.createGhost(tile, c, r,
                                                             spriteManager.getBlueGhostImage(),
                                                             spriteManager.getScaredGhostImage(),
                                                             scatterTarget);
                        ghosts.add(inky);
                    }
                } else if (tile == MapConfig.TILE_ORANGE_GHOST) {
                    Ghost clyde = ghostFactory.createGhost(tile, c, r,
                                                          spriteManager.getOrangeGhostImage(),
                                                          spriteManager.getScaredGhostImage(),
                                                          scatterTarget);
                    ghosts.add(clyde);
                }
            }
        }
        
        // Entities will be set in gameLoop.setEntities() after this method
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderer.render(g, pacman, ghosts, walls, foods, gameLoop);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        // Update game state
        if (currentState.getType() == GameStateType.PLAY) {
            currentState.update();
        }
        
        // Update keyboard controller state
        keyboardController.setGameOver(gameLoop.isGameOver());
        
        // Check for state transitions
        if (gameLoop.isGameOver() && currentState.getType() != GameStateType.GAME_OVER) {
            currentState.exit();
            currentState = new GameOverState();
            currentState.enter();
        }
        
        repaint();
        
        if (gameLoop.isGameOver()) {
            gameTimer.stop();
        }
    }
}

