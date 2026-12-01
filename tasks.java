import java.util.Scanner;

    public class tasks {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // 11.
            int[] a11 = {2, 4, 6, 8, 1, 3, 5, 7};
            int sum11 = a11[1] + a11[3] + a11[5] + a11[7];
            System.out.println("11) Sum: " + sum11);

            // 12.
            int count12 = 0;
            System.out.println("12) Enter 10 integers:");
            for (int i = 0; i < 10; i++) {
                int n = sc.nextInt();
                if (n % 3 == 0) {
                    count12++;
                }
            }
            System.out.println("12) Count: " + count12);

            // 13.
            int[] a13 = {5, 2, 8, 2, 7, 1, 9, 4};
            System.out.println("13) Enter a value to search:");
            int x13 = sc.nextInt();
            int index13 = -1;
            for (int i = 0; i < a13.length; i++) {
                if (a13[i] == x13) {
                    index13 = i;
                    break;
                }
            }
            if (index13 == -1) {
                System.out.println("13) Not found");
            } else {
                System.out.println("13) Index: " + index13);
            }

            // 14.
            int[] a14 = {4, 12, 7, 20, 3, 15, 9};
            System.out.println("14) Enter a limit:");
            int limit14 = sc.nextInt();
            System.out.print("14) Result: ");
            for (int i = 0; i < a14.length; i++) {
                if (a14[i] > limit14) {
                    a14[i] = limit14;
                }
                System.out.print(a14[i] + " ");
            }
            System.out.println();

            // 15.
            int[] prices = {10, 20, 15, 5, 25};
            int total15 = 0;
            for (int i = 0; i < prices.length; i++) {
                total15 += prices[i];
            }
            double average15 = (double) total15 / prices.length;
            System.out.println("15) Total: " + total15 + "; average: " + average15);

            // 16.
            int passed16 = 0;
            System.out.println("16) Enter 6 scores (0-100):");
            for (int i = 0; i < 6; i++) {
                int score = sc.nextInt();
                if (score >= 60) {
                    passed16++;
                }
            }
            System.out.println("16) Passed: " + passed16);

            // 17.
            int[] a17 = {1, 3, 5, 2, 4, 6};
            int[] doubled17 = new int[a17.length];
            for (int i = 0; i < a17.length; i++) {
                doubled17[i] = a17[i] * 2;
            }
            System.out.print("17) Original: ");
            for (int i = 0; i < a17.length; i++) {
                System.out.print(a17[i] + " ");
            }
            System.out.print("\n17) Doubled:  ");
            for (int i = 0; i < doubled17.length; i++) {
                System.out.print(doubled17[i] + " ");
            }
            System.out.println();

            // 18.
            int[] a18 = {1, 2, 3, 4, 5, 6};
            int[] b18 = {1, 8, 3, 9, 5, 0};
            int matches18 = 0;
            for (int i = 0; i < a18.length; i++) {
                if (a18[i] == b18[i]) {
                    matches18++;
                }
            }
            System.out.println("18) Matches: " + matches18);

            // 19.
            int[][] m19 = {
                    {1, 2, 3},
                    {4, 5, 6},
                    {7, 8, 9}
            };
            for (int i = 0; i < m19.length; i++) {
                int rowSum = 0;
                for (int j = 0; j < m19[i].length; j++) {
                    rowSum += m19[i][j];
                }
                System.out.println("19) Row " + i + " sum: " + rowSum);
            }

            // 20.
            int[][] m20 = {
                    {2, 8, 3, 1},
                    {9, 4, 6, 5},
                    {7, 0, 11, 2}
            };
            for (int i = 0; i < m20.length; i++) {
                int max = m20[i][0];
                for (int j = 1; j < m20[i].length; j++) {
                    if (m20[i][j] > max) {
                        max = m20[i][j];
                    }
                }
                System.out.println("20) Row " + i + " max: " + max);
            }
        }
    }

