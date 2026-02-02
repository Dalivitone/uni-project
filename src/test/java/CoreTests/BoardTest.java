package CoreTests;

import org.junit.Test;
import sk.tuke.kpi.kp.taptiles.core.Board;
import sk.tuke.kpi.kp.taptiles.core.Tile;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    @Test
    public void testInitialization() {
        Board board = new Board(4);
        assertEquals(4, board.getSize());
    }
    @Test
    public void testGetTile() {
        Board board = new Board(4);
        Tile tile = board.getTile(1, 1);
        assertEquals(1, tile.getRow());
        assertEquals(1, tile.getCol());
    }
    @Test
    public void testIsPairable() {
        Board board = new Board(4);
        Tile tile1 = new Tile('A', 1, 1);
        Tile tile2 = new Tile('A', 1, 2);
        tile1.setFree(true);
        tile2.setFree(true);
        assertFalse(board.isPairable(tile1, tile1));
        assertTrue(board.isPairable(tile1, tile2));
        Tile tile3 = new Tile('B', 1, 3);
        tile3.setFree(true);
        assertFalse(board.isPairable(tile1, tile3));
    }
    @Test
    public void testRemove() {
        Board board = new Board(4);
        Tile tile1 = new Tile('A', 1, 1);
        Tile tile2 = new Tile('A', 1, 2);
        tile1.setFree(true);
        tile2.setFree(true);
        assertFalse(tile1.isRemoved());
        assertFalse(tile2.isRemoved());
        board.remove(tile1, tile2);
        assertTrue(tile1.isRemoved());
        assertTrue(tile2.isRemoved());
    }
    @Test
    public void testIsWon() {
        Board board = new Board(4);
        assertFalse(board.isWon());
        for(int row = 1; row <= 4; row++) {
            for(int col = 1; col <= 4; col++) {
                board.getTile(row, col).setRemoved(true);
            }
        }
        assertTrue(board.isWon());
    }

    @Test
    public void testHasMoves() {
        Board board = new Board(4);
        assertTrue(board.hasMoves());
        for (int row = 1; row <= board.getSize(); row++) {
            for (int col = 1; col <= board.getSize(); col++) {
                board.getTile(row, col).setRemoved(true);
            }
        }
        board.updateTiles();
        assertFalse(board.hasMoves());
    }

    @Test
    public void testCountPossiblePairs() {
        Board board = new Board(4);
        int count = board.countPossiblePairs();
        assertTrue(count > 0);

        for (int row = 1; row <= board.getSize(); row++) {
            for (int col = 1; col <= board.getSize(); col++) {
                board.getTile(row, col).setRemoved(true);
            }
        }
        board.updateTiles();
        assertEquals(0, board.countPossiblePairs());
    }
}
