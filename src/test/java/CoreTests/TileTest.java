package CoreTests;

import org.junit.Test;
import sk.tuke.kpi.kp.taptiles.core.Tile;

import static org.junit.jupiter.api.Assertions.*;

public class TileTest {
    @Test
    public void testInitialization() {
        Tile tile = new Tile('A', 1, 1);
        assertEquals('A', tile.getSymbol());
        assertEquals(1, tile.getRow());
        assertEquals(1, tile.getCol());
        assertFalse(tile.isRemoved());
        assertFalse(tile.isFree());
    }
}
