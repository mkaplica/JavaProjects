package org.example;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReadFile {
    File file = new File("C:\\Programming\\Programowanko\\JezykiProgramowaniaITEsem3\\lab5\\src\\dane.txt");

    public GameBoard readFile() throws Exception {
        Scanner scanner = new Scanner(file);
        List<String> list = new ArrayList<>();

        while (scanner.hasNextLine()) {
            list.add(scanner.nextLine());
        }

        int x_axis = Integer.parseInt(list.get(0));
        if (x_axis < 3)
            throw new Exception();

        int y_axis = Integer.parseInt(list.get(1));
        if (y_axis < 3)
            throw new Exception();

        int number_of_iterations = Integer.parseInt(list.get(2));
        if (number_of_iterations < 1)
            throw new Exception();

        int number_of_alive_cells = Integer.parseInt(list.get(3));
        if (number_of_alive_cells < list.size() - 4)
            throw new Exception();

        GameBoard board = new GameBoard(x_axis, y_axis, number_of_iterations);

        for (int i = 4; i < list.size(); i++) {
            String[] parse = list.get(i).split(" ");
            int x = Integer.parseInt(parse[0]);
            if (x >= x_axis)
                throw new Exception();
            int y = Integer.parseInt(parse[1]);
            if (y >= y_axis)
                throw new Exception();
            board.setBoard(x, y);
        }
        scanner.close();

        return board;
    }
}
