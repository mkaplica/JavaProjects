package org.example;

import java.util.concurrent.CountDownLatch;

public class Game implements Runnable {
    private final GameBoard board;
    private final int startRow;
    private final int endRow;
    private final CountDownLatch latch;
    private final int threadId;

    public Game(GameBoard board, int startRow, int endRow, CountDownLatch latch, int threadId) {
        this.board = board;
        this.startRow = startRow;
        this.endRow = endRow;
        this.latch = latch;
        this.threadId = threadId;
    }

    @Override
    public void run() {
        try {
            for (int row = startRow; row <= endRow; row++) {
                for (int column = 0; column < board.getColumns(); column++) {
                    int aliveNeighbors = countAliveNeighbors(row, column);
                    boolean nextState = (board.isAlive(row, column) && (aliveNeighbors == 2 || aliveNeighbors == 3)) ||
                            (!board.isAlive(row, column) && aliveNeighbors == 3);
                    board.setNextState(row, column, nextState);
                }
            }
            System.out.printf("Thread %d processed rows %d to %d%n", threadId, startRow, endRow);
        } finally {
            latch.countDown();
        }
    }

    private int countAliveNeighbors(int row, int column) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if ((i != 0 || j != 0) && board.isAlive(row + i, column + j))
                        count++;
            }
        }
        return count;
    }
}
