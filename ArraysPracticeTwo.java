import java.util.Scanner;

public class ArraysPracticeTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 1
        int[] a1 = {4, 7, 9, 2, 5, 8, 1, 6};
        for (int i = 0; i < a1.length; i += 2) {
            System.out.print(a1[i] + " ");
        }
        System.out.println();

        // 2
        int[] a2 = {3, -2, 0, 7, -4, 5, 0, 0, 0, 0};
        int s = 0;
        for (int i = 0; i < a2.length; i++) {
            if (a2[i] > 0) s += a2[i];
        }
        System.out.println("Sum: " + s);

        // 3
        int[] a3 = new int[8];
        int c3 = 0;
        for (int i = 0; i < 8; i++) {
            System.out.print("Enter value: ");
            a3[i] = sc.nextInt();
            if (a3[i] >= 10 && a3[i] <= 20) c3++;
        }
        System.out.println("Count: " + c3);

        // 4
        int[] a4 = {8, 3, 5, 3, 9, 2, 6};
        int min = a4[0], idx = 0;
        for (int i = 1; i < a4.length; i++) {
            if (a4[i] < min) {
                min = a4[i];
                idx = i;
            }
        }
        System.out.println("Min: " + min + ", index: " + idx);

        // 5
        int[] a5 = {1, 4, -2, 0, 8, 3};
        for (int i = 0; i < a5.length; i++) {
            a5[i] += 5;
            System.out.print(a5[i] + " ");
        }
        System.out.println();

        // 6
        int[] a6 = {6, 9, 3, 8, 6, 10, 2, 7};
        int c6 = 0;
        for (int i = 1; i < a6.length; i++) {
            if (a6[i] > a6[1]) c6++;
        }
        System.out.println("Count: " + c6);

        // 7
        int[] a7 = {3, 8, 5, 2, 7, 4, 9, 6};
        int[] b7 = new int[a7.length];
        int c7 = 0;
        for (int i = 0; i < a7.length; i++) {
            if (a7[i] % 2 == 0) {
                b7[c7] = a7[i];
                c7++;
            }
        }
        for (int i = 0; i < c7; i++) {
            System.out.print(b7[i] + " ");
        }
        System.out.println();

        // 8
        int[] t = {18, 20, 22, 19, 21, 24, 16};
        int st = 0;
        for (int i = 0; i < t.length; i++) st += t[i];
        double avg = (double) st / t.length;
        int c8 = 0;
        for (int i = 0; i < t.length; i++) {
            if (t[i] > avg) c8++;
        }
        System.out.println("Average: " + avg + "; above: " + c8);

        // 9
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}};
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1[i].length; j++) {
                System.out.print(m1[i][j] + " ");
            }
            System.out.println();
        }

        // 10
        int[][] m2 = {{0, 2, 3}, {4, 0, 6}, {0, 8, 0}};
        int z = 0;
        for (int i = 0; i < m2.length; i++) {
            for (int j = 0; j < m2[i].length; j++) {
                if (m2[i][j] == 0) z++;
            }
        }
        System.out.println("Zeros: " + z);
    }
}