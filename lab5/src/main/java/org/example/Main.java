package org.example;

import java.util.Scanner;
import java.util.concurrent.CountDownLatch;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberOfThreads;
        while (true) {
            System.out.println("Enter number of availible threads: ");
            numberOfThreads = scanner.nextInt();
            if (numberOfThreads < 1) {
                System.out.println("Invalid number of threads! Try again.");
            }
            else
                break;
        }
        scanner.close();

        try {
            GameBoard board = new ReadFile().readFile();
            board.printBoard();

            int rowsPerThread = board.getRows() / numberOfThreads;

            for (int i = 0; i < board.getIterations(); i++) {
                CountDownLatch latch = new CountDownLatch(numberOfThreads);

                for (int threadId = 0; threadId < numberOfThreads; threadId++) {
                    int startRow = threadId * rowsPerThread;
                    int endRow;

                    if(threadId == numberOfThreads - 1)
                        endRow = board.getRows() - 1;
                    else
                        endRow = startRow + rowsPerThread - 1;

                    Thread game = new Thread(new Game(board, startRow, endRow, latch, threadId));
                    game.start();
                }

                latch.await();
                board.swapBuffers();
                board.printBoard();
            }
        } catch (Exception e) {
            System.out.println("Invalid text file input! Try again.");
        }
    }
}