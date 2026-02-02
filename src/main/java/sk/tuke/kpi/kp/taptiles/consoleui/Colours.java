package sk.tuke.kpi.kp.taptiles.consoleui;

import sk.tuke.kpi.kp.taptiles.core.Tile;

public class Colours {
    private static final String BLACK = "\u001B[30m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";

    public static final String RESET = "\u001B[0m";

    private static final String[] COLOURS = {RED, GREEN, YELLOW, BLUE, PURPLE, CYAN};

    public static String getColour(Tile tile) {
        if(tile.isRemoved()) {
            return "";
        }
        if(tile.isFree()) {
            return COLOURS[(tile.getSymbol() - 'A') % COLOURS.length];
        } else {
            return BLACK;
        }
    }
}
