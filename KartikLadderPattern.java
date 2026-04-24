/*
 *  Kartik’s Ladder Pattern
 *  © 2025 Kartik Jha
 *  Licensed under the MIT License
 *
 *  Description:
 *  Prints progressive numbers in rows with the sum of each row appended.
 */

public class KartikLadderPattern {
    public static void main(String[] args) {
        int rows = 5;  // Number of rows
        int cols = 5;  // Numbers in each row

        for (int i = 1; i <= rows; i++) {
            int sum = 0;

            for (int j = i; j < i + cols; j++) {
                System.out.print(j + " ");
                sum += j;
            }

            System.out.println(sum);
        }
    }
}
