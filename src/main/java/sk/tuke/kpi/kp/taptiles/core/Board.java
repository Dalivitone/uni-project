package sk.tuke.kpi.kp.taptiles.core;

import sk.tuke.kpi.kp.taptiles.consoleui.Colours;

import java.util.ArrayList;
import java.util.Collections;

public class Board {
    private Tile grid[][];
    private int size;

    public Board(int size) {
        this.size = size;
        this.grid = new Tile[size][size];
        initialize();
    }

    private void initialize() {
        ArrayList<Character> list = new ArrayList<>();
        int pairs = (size * size) / 2;
        char symbol = 'A';
        for(int i = 0; i < pairs; i++) {
            list.add(symbol);
            list.add(symbol);
            if(symbol == 'F') {
                symbol = 'A';
            } else {
                symbol++;
            }
        }
        Collections.shuffle(list);
        int tileIndex = 0;
        for(int row = 0; row < size; row++) {
            for(int col = 0; col < size; col++) {
                grid[row][col] = new Tile(list.get(tileIndex++), row + 1, col + 1);
            }
        }
        updateTiles();
    }

    public void updateTiles() {
        boolean leftFree;
        boolean rightFree;
        boolean isFree;
        for(int row = 0; row < size; row++) {
            for(int col = 0; col < size; col++) {
                Tile tile = grid[row][col];
                if(!tile.isRemoved()) {
                    if(col == 0) {
                        leftFree = true;
                    } else {
                        leftFree = grid[row][col - 1].isRemoved();
                    }
                    if(col == size - 1) {
                        rightFree = true;
                    } else {
                        rightFree = grid[row][col + 1].isRemoved();
                    }
                    if(leftFree) {
                        isFree = true;
                    } else if(rightFree) {
                        isFree = true;
                    } else {
                        isFree = false;
                    }
                    tile.setFree(isFree);
                }
            }
        }
    }

    public void draw() {
        System.out.print("    ");
        for(int col = 1; col <= size; col++) {
            System.out.printf("%4d", col);
        }
        System.out.println();
        for(int row = 0; row < size; row++) {
            System.out.printf("%4d", row + 1);
            for(int col = 0; col < size; col++) {
                Tile tile = grid[row][col];
                if(tile.isRemoved()) {
                    System.out.print("   .");
                } else {
                    System.out.print("   " + Colours.getColour(tile) + tile.getSymbol() + Colours.RESET);
                }
            }
            System.out.println();
        }
    }

    public boolean isPairable(Tile tile1, Tile tile2) {
        if(tile1 == null || tile2 == null) {
            return false;
        }
        if(tile1.isRemoved() || tile2.isRemoved()) {
            return false;
        }
        if(tile1.getRow() == tile2.getRow() && tile1.getCol() == tile2.getCol()) {
            return false;
        }
        if(tile1.getSymbol() != tile2.getSymbol()) {
            return false;
        }
        if(!tile1.isFree() || !tile2.isFree()) {
            return false;
        }
        return true;
    }

    public void remove(Tile tile1, Tile tile2) {
        if(isPairable(tile1, tile2)) {
            tile1.setRemoved(true);
            tile2.setRemoved(true);
            updateTiles();
        }
    }

    public boolean isWon() {
        for(Tile[] row : grid) {
            for(Tile tile : row) {
                if(tile.isRemoved() == false) {
                    return false;
                }
            }
        }
        return true;
    }

    private ArrayList<Tile> freeTiles() {
        ArrayList<Tile> freeTiles = new ArrayList<>();
        for(Tile[] row : grid) {
            for(Tile tile : row) {
                if(!tile.isRemoved() && tile.isFree()) {
                    freeTiles.add(tile);
                }
            }
        }
        return freeTiles;
    }

    public int countPossiblePairs() {
        ArrayList<Tile> freeTiles = freeTiles();
        int count = 0;
        for(int i = 0; i < freeTiles.size(); i++) {
            for(int j = i + 1; j < freeTiles.size(); j++) {
                if (isPairable(freeTiles.get(i), freeTiles.get(j))) {
                    count++;
                }
            }
        }
        return count;
    }

    public boolean hasMoves() {
        return countPossiblePairs() > 0;
    }

    public Tile getTile(int row, int col) {
        return grid[row -1][col - 1];
    }

    public int getSize() {
        return this.size;
    }
}
