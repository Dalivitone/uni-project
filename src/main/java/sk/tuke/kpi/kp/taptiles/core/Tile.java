package sk.tuke.kpi.kp.taptiles.core;

public class Tile {
    private char symbol;
    private int row;
    private int col;
    private boolean removed;
    private boolean free;

    public Tile(char symbol, int row, int col) {
        this.symbol = symbol;
        this.row = row;
        this.col = col;
        this.removed = false;
        this.free = false;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public boolean isRemoved() {
        return removed;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void setRemoved(boolean removed) {
        this.removed = removed;
    }

    public boolean isFree() {
        return free;
    }

    public void setFree(boolean free) {
        this.free = free;
    }
}