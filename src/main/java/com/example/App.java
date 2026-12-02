package com.example;

/**
 * Lop chay chuong trinh vi du: goi phuong thuc classify() voi
 * vai du lieu mau va in ket qua ra man hinh.
 */
public class App {

    public static void main(String[] args) {
        int[][] testInputs = {
                null,               // NO_DATA
                new int[] {},       // NO_DATA
                new int[] {-5},     // INVALID
                new int[] {50, 105},// INVALID
                new int[] {95, 92}, // EXCELLENT
                new int[] {85},     // GOOD
                new int[] {60, 45}, // AVERAGE
                new int[] {30, 40}  // POOR
        };

        for (int[] input : testInputs) {
            System.out.println("classify(" + java.util.Arrays.toString(input) + ") = "
                    + ScoreAnalyzer.classify(input));
        }
    }
}
