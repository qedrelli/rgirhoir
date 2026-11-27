package classWork;

import java.util.Arrays;

public class task7 {
    public static void main(String[] args) {
        int[] numbers = {8, 4, 5, 7, 9, 2, 3, 1};
        int count = 0;
        for (int n : numbers) {
            if (n % 2 == 0) count++;
        }

        int[] evens = new int[count];
        int j = 0;
        for (int n : numbers) {
            if (n % 2 == 0) {
                evens[j] = n;
                j++;
            }

        }
        System.out.println(Arrays.toString(evens));
    }
}
