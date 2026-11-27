package classWork;

public class task2 {
    public static void main(String[] args) {
        int [] numbers = {1, 2, 4, 6, 9, -5, -7,-4,-8, 0};
                int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                System.out.println(numbers[i] + " больше нуля");
                sum += numbers[i];
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " меньше нуля");
            } else {
                System.out.println(numbers[i] + " равно нулю");
            }
        }

        System.out.println("Сумма положительных: " + sum);
    }
}


;
