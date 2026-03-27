package org.example;

public class GameBoard {
    private int rows;
    private int columns;
    private int iterations;
    private boolean[][] currentBuffer;
    private boolean[][] nextBuffer;

    public GameBoard(int rows, int columns, int iterations) {
        this.rows = rows;
        this.columns = columns;
        this.iterations = iterations;
        this.currentBuffer = new boolean[rows][columns];
        this.nextBuffer = new boolean[rows][columns];
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public int getIterations() {
        return iterations;
    }

    public boolean isAlive(int row, int column) {
        int wrappedRow = (row + rows) % rows;
        int wrappedColumn = (column + columns) % columns;
        return currentBuffer[wrappedRow][wrappedColumn];
    }

    public void setNextState(int row, int column, boolean state) {
        nextBuffer[row][column] = state;
    }

    public void swapBuffers() {
        boolean[][] temp = currentBuffer;
        currentBuffer = nextBuffer;
        nextBuffer = temp;
    }

    public void printBoard() {
        for (boolean[] row : currentBuffer) {
            for (boolean cell : row) {
                if (cell)
                    System.out.print("x");
                else
                    System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void setBoard(int row, int column) {
            currentBuffer[row][column] = true;
    }
}
