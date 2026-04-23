package org.example;

public class MathOperations {
        public int factorial(int n) {
            int res = 1;
            for (int i = 1; i <= n; i++) res *= i;
            return res;
        }

        public double triangleArea(double base, double height) {
            return 0.5 * base * height;
        }

        public int add(int a, int b) { return a + b; }
        public int subtract(int a, int b) { return a - b; }
        public int multiply(int a, int b) { return a * b; }
        public double divide(int a, int b) { return (double) a / b; }

        public String compare(int a, int b) {
            if (a > b) return "a > b";
            if (a < b) return "a < b";
            return "a == b";
        }
}

