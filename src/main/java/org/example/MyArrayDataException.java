package org.example;

public class MyArrayDataException extends Exception {
    public MyArrayDataException(int row, int col) {
        super("Ошибка в ячейке: строка " + (row + 1) + ", столбец " + (col + 1));
    }
}