// Noppadon Hemathad
// 692115023
// I wrote this code myself and did not use generative AI to produce any part of it.

import java.util.Scanner;
import java.util.StringTokenizer;
import java.io.File;
import java.io.FileNotFoundException;

public class Tutorial2 {
    public static void main(String[] args) throws FileNotFoundException {

        double[] col1 = new double[100];
        double[] col2 = new double[100];
        int count = 0;

        Scanner in = new Scanner(new File("data.csv"));

        while (in.hasNextLine()) {
            String line = in.nextLine();
            StringTokenizer st = new StringTokenizer(line, ",");
            col1[count] = Double.parseDouble(st.nextToken().trim());
            col2[count] = Double.parseDouble(st.nextToken().trim());
            count++;
        }

        in.close();

        System.out.println("Read " + count + " rows from data.csv");

        double sum1 = 0;
        double sum2 = 0;

        for (int i = 0; i < count; i++) {
            sum1 += col1[i];
            sum2 += col2[i];
        }

        System.out.printf("Sum of colum 1: %.2f%n", sum1);
        System.out.printf("Sum of colum 2: %.2f%n", sum2);

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("Search for (press Enter to finish) : ");
            String line = sc.nextLine();

            if (line.isEmpty()) {
                break;
            }

            double target = Double.parseDouble(line);
            int rowInCol1 = linearSearch(col1, count, target);
            int rowInCol2 = (rowInCol1 == -1) ? linearSearch(col2, count, target) : -1;

            if (rowInCol1 != -1) {
                System.out.println(line + " found in column 1, row " + (rowInCol1 + 1));
            } else if (rowInCol2 != -1) {
                System.out.println(line + " found in column 2, row " + (rowInCol2 + 1));
            } else {
                System.out.println(line + " not found");
            }
        }

        sc.close();
    }

    static int linearSearch(double[] arr, int count, double target) {
        for (int i = 0; i < count; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
