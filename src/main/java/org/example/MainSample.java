package org.example;

public class MainSample {

    public static void main(String[] args) {

        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] badDataArray = {
                {"1", "2", "3", "4"},
                {"5", "X", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            System.out.println("Сумма массива: " + checkAndSum(correctArray));
            System.out.println("Пытаемся посчитать массив...");
            checkAndSum(badDataArray);
        }

        catch (MyArraySizeException e) {
            System.out.println("Критическая ошибка: " + e.getMessage());
        }

        catch (MyArrayDataException e) {
            System.out.println("Ошибка в данных: " + e.getMessage());
        }

        try {
            int[] smallArr = {1, 2};
            System.out.println(smallArr[10]); // Пытаемся взять 10-й элемент, которого нет
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймали стандартную ошибку: Выход за границы массива!");
        }
    }


    public static int checkAndSum(String[][] arr) throws MyArraySizeException, MyArrayDataException {

        if (arr.length != 4) throw new MyArraySizeException("Массив должен быть 4х4!");
        for (int i = 0; i < 4; i++) {
            if (arr[i].length != 4) throw new MyArraySizeException("Массив должен быть 4х4!");
        }

        int sum = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                try {

                    sum += Integer.parseInt(arr[i][j]);
                } catch (NumberFormatException e) {

                    throw new MyArrayDataException(i, j);
                }
            }
        }
        return sum;
    }
}