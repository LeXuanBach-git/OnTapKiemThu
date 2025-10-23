package org.example.demo;

public class CalculatorArray {
    public int array(int [] array) {
        if (array == null) {
            throw new IllegalArgumentException("array is null");
        }

        int sum = 0;
        for (int num : array) {
            if (num < 0 || num > 1000) {
                throw new IllegalArgumentException("num is out of range");
            }
            sum += num;
        }
        return sum;
    }
}
