package org.example;



        public class Exercise1 {

            public static void main(String[] args) {
                printThreeWords();
                checkSumSign();
            }

            public static void printThreeWords() {
                System.out.println("Orange\nBanana\nApple");
            }
            public static void checkSumSign() {

                    int a = -3;
                    int b = 3;
                    int sum = a+b;
                    if ( sum>= 0) {
                        System.out.println("Сумма положительная");
                    }
                    else {
                        System.out.println("Сумма отрицательная");
                    }
            }
        }

