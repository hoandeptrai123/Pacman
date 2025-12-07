package core.map;

import utils.MapConfig;
import java.util.*;

/**
 * Loads and parses the tile map from string representation.
 */
public class TileMapLoader {
    private final String[] tileMap;
    
    public TileMapLoader(String[] tileMap) {
        this.tileMap = tileMap;
    }
    
    /**
     * Get the default tile map.
     */
    public static String[] getDefaultTileMap() {
        return new String[]{
            "XXXXXXXXXXXXXXXXXXX",
            "X        X        X",
            "X XX XXX X XXX XX X",
            "X                 X",
            "X XX X XXXXX X XX X",
            "X    X       X    X",
            "XXXX XXXX XXXX XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXrXX X XXXX",
            "O       bpo       O",
            "XXXX X XXXXX X XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXXXX X XXXX",
            "X        X        X",
            "X XX XXX X XXX XX X",
            "X  X     P     X  X",
            "XX X X XXXXX X X XX",
            "X    X   X   X    X",
            "X XXXXXX X XXXXXX X",
            "X                 X",
            "XXXXXXXXXXXXXXXXXXX"
        };
    }
    
    /**
     * Check if a tile is a wall.
     */
    public boolean isWall(int row, int col) {
        if (row < 0 || row >= tileMap.length || col < 0 || col >= tileMap[row].length()) {
            return true;
        }
        return tileMap[row].charAt(col) == MapConfig.TILE_WALL;
    }
    
    /**
     * Check if a tile is walkable (not a wall and not skip).
     */
    public boolean isWalkable(int row, int col) {
        if (row < 0 || row >= tileMap.length || col < 0 || col >= tileMap[row].length()) {
            return false;
        }
        char tile = tileMap[row].charAt(col);
        return tile != MapConfig.TILE_WALL && tile != MapConfig.TILE_SKIP;
    }
    
    /**
     * Get the character at a specific tile position.
     */
    public char getTile(int row, int col) {
        if (row < 0 || row >= tileMap.length || col < 0 || col >= tileMap[row].length()) {
            return MapConfig.TILE_WALL;
        }
        return tileMap[row].charAt(col);
    }
    
    /**
     * Get all positions of a specific tile type.
     */
    public List<int[]> getTilePositions(char tileType) {
        List<int[]> positions = new ArrayList<>();
        for (int r = 0; r < tileMap.length; r++) {
            for (int c = 0; c < tileMap[r].length(); c++) {
                if (tileMap[r].charAt(c) == tileType) {
                    positions.add(new int[]{c, r});
                }
            }
        }
        return positions;
    }
    
    public int getRowCount() {
        return tileMap.length;
    }
    
    public int getColumnCount() {
        return tileMap.length > 0 ? tileMap[0].length() : 0;
    }
}

