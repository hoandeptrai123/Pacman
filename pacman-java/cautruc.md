# Cấu Trúc Dự Án Pacman Java

## Tổng Quan

Dự án Pacman Java được tổ chức theo kiến trúc modular, tách biệt rõ ràng giữa các thành phần: core engine, entities, UI, và utilities.

---

## 1. Cấu Trúc Thư Mục

```
pacman-java/
├── core/                          # Core game logic
│   ├── engine/                    # Game engine systems
│   │   ├── CollisionSystem.java   # Xử lý collision
│   │   ├── GameLoop.java         # Game loop chính
│   │   ├── MovementSystem.java   # Xử lý movement
│   │   └── TileValidator.java    # Validate tile positions
│   │
│   ├── entity/                    # Game entities
│   │   ├── Entity.java           # Base class cho tất cả entities
│   │   ├── MovingEntity.java     # Base class cho entities có thể di chuyển
│   │   ├── Pacman.java           # Player entity
│   │   ├── Food.java             # Food pellets
│   │   ├── Wall.java             # Wall tiles
│   │   │
│   │   └── ghost/                # Ghost implementations
│   │       ├── Ghost.java        # Abstract ghost class
│   │       ├── Blinky.java      # Red ghost
│   │       ├── Pinky.java       # Pink ghost
│   │       ├── Inky.java        # Blue ghost
│   │       ├── Clyde.java        # Orange ghost
│   │       │
│   │       ├── GhostFactory.java           # Factory pattern
│   │       ├── GhostState.java             # State interface
│   │       ├── GhostContext.java           # Context cho state
│   │       ├── ScatterState.java           # Scatter state
│   │       ├── ChaseState.java             # Chase state
│   │       ├── FrightenedState.java        # Frightened state
│   │       ├── EatenState.java             # Eaten state
│   │       │
│   │       ├── GhostMovementStrategy.java      # Strategy interface
│   │       ├── BlinkyChaseStrategy.java        # Direct chase
│   │       ├── PinkyAmbushStrategy.java        # Ambush strategy
│   │       ├── InkySupportStrategy.java        # Support strategy
│   │       └── ClydeRandomStrategy.java       # Random strategy
│   │
│   ├── graph/                    # Graph data structure
│   │   ├── Graph.java           # Adjacency list graph
│   │   ├── Node.java            # Graph node
│   │   └── Edge.java            # Graph edge
│   │
│   ├── map/                      # Map loading
│   │   ├── TileMapLoader.java   # Load tile map từ string
│   │   └── GraphBuilder.java    # Build graph từ tile map
│   │
│   ├── pathfinding/             # Pathfinding algorithms
│   │   ├── PathfindingAlgorithm.java  # Interface
│   │   ├── BFS.java             # Breadth-First Search
│   │   ├── AStar.java           # A* algorithm
│   │   └── Dijkstra.java        # Dijkstra's algorithm
│   │
│   └── state/                    # Game states
│       ├── GameState.java       # State interface
│       ├── PlayState.java        # Playing state
│       ├── PauseState.java       # Paused state
│       └── GameOverState.java    # Game over state
│
├── ui/                           # User interface
│   ├── input/                    # Input handling
│   │   └── KeyboardController.java  # Keyboard input
│   │
│   └── render/                  # Rendering
│       ├── Renderer.java        # Main renderer
│       └── SpriteManager.java   # Sprite loading & caching
│
├── utils/                        # Utilities
│   ├── GameConfig.java          # Game constants
│   └── MapConfig.java           # Map constants
│
├── App.java                      # Entry point
├── PacManGame.java              # Main game panel
├── PacMan.java                  # Original file (kept for reference)
│
└── [Image files]                # Sprites
    ├── wall.png
    ├── pacmanUp.png
    ├── pacmanDown.png
    ├── pacmanLeft.png
    ├── pacmanRight.png
    ├── redGhost.png
    ├── pinkGhost.png
    ├── blueGhost.png
    ├── orangeGhost.png
    ├── scaredGhost.png
    ├── cherry.png
    └── powerFood.png
```

---

## 2. Chi Tiết Các Package

### 2.1. core.engine

**Mục đích**: Xử lý game loop, collision, và movement.

#### CollisionSystem.java
- **Chức năng**: Phát hiện và xử lý collisions
- **Methods**:
  - `checkCollision(Entity a, Entity b)`: Kiểm tra collision giữa 2 entities
  - `checkWallCollision(MovingEntity entity)`: Kiểm tra collision với wall
  - `handlePacmanGhostCollision(Pacman, Set<Ghost>)`: Xử lý collision Pacman-Ghost
  - `findFoodAtPosition(int x, int y, Set<Entity>)`: Tìm food tại vị trí

#### GameLoop.java
- **Chức năng**: Game loop chính, quản lý game state
- **Methods**:
  - `update()`: Update game mỗi frame
  - `resetPositions()`: Reset tất cả entities về vị trí ban đầu
  - `resetGame()`: Reset toàn bộ game state
- **State Management**:
  - Score, lives, gameOver, powerPelletActive
  - Game time tracking

#### MovementSystem.java
- **Chức năng**: Xử lý movement cho entities
- **Methods**:
  - `updatePacman(Pacman)`: Update Pacman movement
  - `updateGhost(Ghost)`: Update ghost movement
  - `updateGhosts(Set<Ghost>)`: Update tất cả ghosts
- **Features**:
  - Wall collision handling
  - Wraparound (left/right edges)

#### TileValidator.java
- **Chức năng**: Validate tile positions
- **Methods**:
  - `isValidPosition(int x, int y)`: Kiểm tra vị trí hợp lệ
  - `canMove(int x, int y, char direction)`: Kiểm tra có thể di chuyển
  - `isOutOfBounds(int x, int y)`: Kiểm tra out of bounds

### 2.2. core.entity

**Mục đích**: Định nghĩa tất cả game entities.

#### Entity.java (Abstract Base Class)
- **Fields**: x, y, width, height, startX, startY
- **Methods**:
  - `getX()`, `getY()`, `getWidth()`, `getHeight()`
  - `getCenterX()`, `getCenterY()`
  - `reset()`: Reset về vị trí ban đầu
  - `collidesWith(Entity other)`: Kiểm tra collision

#### MovingEntity.java (Abstract, extends Entity)
- **Fields**: velocityX, velocityY, direction
- **Methods**:
  - `setDirection(char)`: Set direction và update velocity
  - `move()`: Di chuyển entity
  - `moveBack()`: Undo last move
  - `updateVelocity()`: Update velocity dựa trên direction

#### Pacman.java (extends MovingEntity)
- **Fields**: currentImage, upImage, downImage, leftImage, rightImage
- **Methods**:
  - `getCurrentImage()`: Get image hiện tại
  - `setDirection(char)`: Override để update image

#### Food.java (extends Entity)
- **Chức năng**: Food pellets
- **Size**: 4x4 pixels (centered in tile)

#### Wall.java (extends Entity)
- **Chức năng**: Wall tiles
- **Size**: TILE_SIZE x TILE_SIZE

### 2.3. core.entity.ghost

**Mục đích**: Ghost implementations với Strategy và State patterns.

#### Ghost.java (Abstract, extends MovingEntity)
- **Fields**:
  - `graph`: Graph structure
  - `graphBuilder`: Graph builder
  - `normalImage`, `scaredImage`, `currentImage`
  - `currentState`: GhostState (State pattern)
  - `movementStrategy`: GhostMovementStrategy (Strategy pattern)
  - `currentTargetNode`, `currentPath`, `pathIndex`
  - `startNode`, `scatterTarget`
- **Methods**:
  - `update(Pacman, long, boolean)`: Update ghost logic
  - `getCurrentNode()`: Get node hiện tại
  - `computePath(Node, Node)`: Compute path to target
  - `followPath()`: Follow computed path

#### Ghost Types
- **Blinky.java**: Red ghost, direct chase
- **Pinky.java**: Pink ghost, ambush strategy
- **Inky.java**: Blue ghost, support strategy (needs Blinky)
- **Clyde.java**: Orange ghost, random/chase hybrid

#### Ghost States (State Pattern)
- **GhostState.java**: Interface
- **ScatterState.java**: Move to corner
- **ChaseState.java**: Use movement strategy
- **FrightenedState.java**: Run away randomly
- **EatenState.java**: Return to start

#### Ghost Strategies (Strategy Pattern)
- **GhostMovementStrategy.java**: Interface
- **BlinkyChaseStrategy.java**: Direct A* chase
- **PinkyAmbushStrategy.java**: Target 4 tiles ahead
- **InkySupportStrategy.java**: Complex vector calculation
- **ClydeRandomStrategy.java**: Random when far, chase when close

#### GhostFactory.java
- **Chức năng**: Create ghost instances (Factory pattern)
- **Method**: `createGhost(char, int, int, Image, Image, Node)`

### 2.4. core.graph

**Mục đích**: Graph data structure cho pathfinding.

#### Graph.java
- **Data Structure**: Adjacency list
- **Fields**:
  - `adjacencyList`: Map<Node, List<Edge>>
  - `nodeMap`: Map<String, Node> (fast lookup)
- **Methods**:
  - `addNode(Node)`: Add node
  - `addEdge(Node, Node, double)`: Add edge (bidirectional)
  - `getNeighbors(Node)`: Get neighbors (core API)
  - `getEdges(Node)`: Get edges with costs
  - `getNode(int, int)`: Get node by grid coordinates
  - `getAllNodes()`: Get all nodes
  - `containsNode(Node)`: Check node exists
  - `getEdgeCost(Node, Node)`: Get edge cost

#### Node.java
- **Fields**: x, y (pixel), gridX, gridY (grid coordinates)
- **Immutable**: final fields, no setters
- **Methods**: getters, equals(), hashCode(), toString()

#### Edge.java
- **Fields**: target (Node), cost (double)
- **Chức năng**: Represent connection between nodes

### 2.5. core.map

**Mục đích**: Map loading và graph building.

#### TileMapLoader.java
- **Chức năng**: Load và parse tile map từ string array
- **Methods**:
  - `getDefaultTileMap()`: Get default map
  - `isWall(int, int)`: Check if wall
  - `isWalkable(int, int)`: Check if walkable
  - `getTile(int, int)`: Get tile character
  - `getTilePositions(char)`: Get all positions of tile type

#### GraphBuilder.java
- **Chức năng**: Build graph từ tile map
- **Methods**:
  - `buildGraph()`: Build complete graph
  - `createNode(int, int)`: Create node from grid coordinates
  - `connectAdjacentNodes(Graph, Node, int, int)`: Connect neighbors
  - `getNodeAt(Graph, int, int)`: Get node at grid position
  - `findNearestNode(Graph, int, int)`: Find nearest node to pixel position

### 2.6. core.pathfinding

**Mục đích**: Pathfinding algorithms.

#### PathfindingAlgorithm.java
- **Interface**: Contract cho pathfinding algorithms
- **Method**: `findPath(Node start, Node target)`

#### BFS.java
- **Algorithm**: Breadth-First Search
- **Data Structure**: Queue
- **Use Case**: Simple pathfinding, frightened ghosts
- **Time**: O(V + E)

#### AStar.java
- **Algorithm**: A* with Manhattan heuristic
- **Data Structure**: PriorityQueue
- **Use Case**: Intelligent ghost movement
- **Time**: O(b^d) với heuristic tốt

#### Dijkstra.java
- **Algorithm**: Dijkstra's algorithm
- **Data Structure**: PriorityQueue
- **Use Case**: Uniform-cost pathfinding, eaten state
- **Time**: O((V + E) log V)

### 2.7. core.state

**Mục đích**: Game state management.

#### GameState.java
- **Interface**: Contract cho game states
- **Methods**: `enter()`, `update()`, `exit()`, `getType()`

#### PlayState.java
- **Chức năng**: Normal gameplay
- **Method**: `update()` calls `gameLoop.update()`

#### PauseState.java
- **Chức năng**: Paused game
- **Method**: `update()` does nothing

#### GameOverState.java
- **Chức năng**: Game ended
- **Method**: `update()` does nothing

### 2.8. ui.render

**Mục đích**: Rendering system (tách biệt khỏi logic).

#### SpriteManager.java
- **Chức năng**: Load và cache sprites
- **Methods**: Load tất cả sprites, getters cho mỗi sprite
- **Sprites**: wall, ghosts, pacman, food, power pellets

#### Renderer.java
- **Chức năng**: Render game frame
- **Method**: `render(Graphics, Pacman, Set<Ghost>, Set<Entity>, Set<Entity>, GameLoop)`
- **Features**:
  - Draw walls
  - Draw food
  - Draw ghosts
  - Draw Pacman
  - Draw UI (score, lives)

### 2.9. ui.input

**Mục đích**: Input handling.

#### KeyboardController.java
- **Chức năng**: Handle keyboard input
- **Implements**: KeyListener
- **Methods**:
  - `keyReleased(KeyEvent)`: Handle key releases
  - `setGameOver(boolean)`: Set game over state
  - `setOnGameRestart(Runnable)`: Set restart callback
- **Keys**: Arrow keys (UP, DOWN, LEFT, RIGHT)

### 2.10. utils

**Mục đích**: Configuration và utilities.

#### GameConfig.java
- **Constants**:
  - FPS, FRAME_DELAY_MS
  - INITIAL_LIVES, FOOD_SCORE, POWER_PELLET_SCORE, GHOST_SCORE
  - MOVEMENT_SPEED
  - GHOST_SCATTER_DURATION, GHOST_CHASE_DURATION, GHOST_FRIGHTENED_DURATION
  - ANIMATION_FRAME_DELAY

#### MapConfig.java
- **Constants**:
  - ROW_COUNT, COLUMN_COUNT, TILE_SIZE
  - BOARD_WIDTH, BOARD_HEIGHT
  - Tile characters (TILE_WALL, TILE_EMPTY, etc.)
  - FOOD_SIZE, FOOD_OFFSET

---

## 3. Luồng Hoạt Động

### 3.1. Khởi Tạo Game

```
App.main()
    └──> Tạo JFrame
        └──> Tạo PacManGame
            ├──> Khởi tạo systems (TileMapLoader, GraphBuilder, Graph)
            ├──> Load sprites (SpriteManager)
            ├──> Load map (loadMap())
            │   ├──> Parse tile map
            │   ├──> Tạo entities (Pacman, Ghosts, Walls, Foods)
            │   └──> Build graph
            ├──> Khởi tạo GameLoop
            ├──> Khởi tạo Renderer
            ├──> Khởi tạo KeyboardController
            └──> Start game timer
```

### 3.2. Game Loop

```
Timer fires (mỗi 50ms)
    └──> actionPerformed()
        ├──> currentState.update()
        │   └──> gameLoop.update()
        │       ├──> Update game time
        │       ├──> Update power pellet timer
        │       ├──> movementSystem.updatePacman()
        │       ├──> Update ghosts
        │       │   └──> ghost.update()
        │       │       ├──> Check state transition
        │       │       ├──> Get target node (from state/strategy)
        │       │       ├──> Compute path (BFS/A*/Dijkstra)
        │       │       └──> Follow path
        │       ├──> movementSystem.updateGhosts()
        │       ├──> Check collisions
        │       └──> Check food collection
        ├──> Check state transitions
        └──> repaint()
            └──> paintComponent()
                └──> renderer.render()
                    ├──> Draw walls
                    ├──> Draw food
                    ├──> Draw ghosts
                    ├──> Draw Pacman
                    └──> Draw UI
```

### 3.3. Input Handling

```
Key pressed/released
    └──> KeyboardController.keyReleased()
        ├──> If game over: Restart game
        └──> Else: Update Pacman direction
            └──> pacman.setDirection()
                ├──> Update velocity
                └──> Update image
```

### 3.4. Ghost AI Flow

```
Ghost.update()
    ├──> Get current node (from pixel position)
    ├──> Get Pacman node
    ├──> Create GhostContext
    ├──> Check state transition
    │   └──> currentState.checkTransition()
    │       └──> Return new state if needed
    ├──> Get target node
    │   └──> currentState.getTargetNode()
    │       └──> (ChaseState) movementStrategy.getTargetNode()
    ├──> Compute path
    │   └──> pathfindingAlgorithm.findPath()
    │       ├──> BFS: Queue-based search
    │       ├──> A*: PriorityQueue with heuristic
    │       └──> Dijkstra: PriorityQueue with distances
    └──> Follow path
        └──> Update direction based on next node
```

---

## 4. Chức Năng Các Component

### 4.1. Core Engine

| Component | Chức Năng | Dependencies |
|-----------|-----------|--------------|
| **GameLoop** | Quản lý game loop, state | CollisionSystem, MovementSystem, GraphBuilder |
| **CollisionSystem** | Phát hiện collisions | TileMapLoader |
| **MovementSystem** | Xử lý movement | CollisionSystem |
| **TileValidator** | Validate positions | TileMapLoader |

### 4.2. Entities

| Component | Chức Năng | Dependencies |
|-----------|-----------|--------------|
| **Entity** | Base class cho entities | None |
| **MovingEntity** | Base cho entities di chuyển | Entity |
| **Pacman** | Player entity | MovingEntity |
| **Ghost** | Abstract ghost class | MovingEntity, Graph, GraphBuilder |
| **Food/Wall** | Static entities | Entity |

### 4.3. Graph & Pathfinding

| Component | Chức Năng | Dependencies |
|-----------|-----------|--------------|
| **Graph** | Adjacency list structure | Node, Edge |
| **Node** | Graph node | None |
| **Edge** | Graph edge | Node |
| **GraphBuilder** | Build graph từ map | TileMapLoader |
| **BFS/A*/Dijkstra** | Pathfinding algorithms | Graph |

### 4.4. UI

| Component | Chức Năng | Dependencies |
|-----------|-----------|--------------|
| **Renderer** | Render game frame | SpriteManager |
| **SpriteManager** | Load sprites | None |
| **KeyboardController** | Handle input | Pacman |

---

## 5. Data Flow

### 5.1. Map Loading Flow

```
TileMapLoader
    └──> Parse string array
        └──> GraphBuilder
            ├──> Create nodes for walkable tiles
            └──> Connect adjacent nodes
                └──> Graph (adjacency list)
```

### 5.2. Pathfinding Flow

```
Ghost needs path
    └──> Get target node (from state/strategy)
        └──> Get current node (from pixel position)
            └──> PathfindingAlgorithm.findPath()
                ├──> BFS: Queue-based
                ├──> A*: PriorityQueue + heuristic
                └──> Dijkstra: PriorityQueue + distances
                    └──> Return List<Node>
                        └──> Ghost follows path
```

### 5.3. Rendering Flow

```
repaint() called
    └──> paintComponent()
        └──> Renderer.render()
            ├──> Clear screen
            ├──> Draw walls
            ├──> Draw food
            ├──> Draw ghosts (with current image)
            ├──> Draw Pacman (with current image)
            └──> Draw UI (score, lives)
```

---

## 6. Dependencies Graph

```
App
└──> PacManGame
    ├──> TileMapLoader
    ├──> GraphBuilder ──> Graph ──> Node, Edge
    ├──> CollisionSystem ──> TileMapLoader
    ├──> MovementSystem ──> CollisionSystem
    ├──> GameLoop ──> CollisionSystem, MovementSystem, GraphBuilder
    ├──> SpriteManager
    ├──> Renderer ──> SpriteManager
    ├──> KeyboardController ──> Pacman
    └──> Entities
        ├──> Pacman ──> MovingEntity ──> Entity
        ├──> Ghost ──> MovingEntity ──> Entity
        │   ├──> Graph
        │   ├──> GraphBuilder
        │   ├──> GhostState (ScatterState, ChaseState, etc.)
        │   └──> GhostMovementStrategy (BlinkyChaseStrategy, etc.)
        ├──> Food ──> Entity
        └──> Wall ──> Entity
```

---

## 7. Tổng Kết

### Cấu Trúc:
✅ **Modular**: Tách biệt rõ ràng các components
✅ **Layered**: Core → Entity → UI
✅ **Organized**: Packages theo chức năng

### Chức Năng:
✅ **Game Engine**: Game loop, collision, movement
✅ **Entity System**: Entities với inheritance hierarchy
✅ **Graph System**: Graph structure cho pathfinding
✅ **Pathfinding**: BFS, A*, Dijkstra algorithms
✅ **AI System**: Ghost AI với Strategy & State patterns
✅ **Rendering**: Separated rendering system
✅ **Input**: Keyboard input handling
✅ **Configuration**: Centralized config classes

### Design:
✅ **OOP**: Inheritance, polymorphism, encapsulation
✅ **Design Patterns**: Strategy, State, Factory
✅ **DSA**: Graph, pathfinding algorithms
✅ **Separation of Concerns**: Logic tách biệt rendering
✅ **Extensibility**: Dễ thêm features mới

---

**Kết luận**: Dự án có cấu trúc rõ ràng, tổ chức tốt, và dễ mở rộng, phù hợp cho một game engine chuyên nghiệp.

