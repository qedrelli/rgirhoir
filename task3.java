package classWork;

public class task3 {
    public static void main(String[] args) {
        int[] numbers = {2, 5, 7, 6, 9, 14, 10, 20, 12, 56};
        int sum = 0;
        for(int i =0; i<numbers.length; i++) {
            if (numbers[i] >= 10 && numbers[i] <= 20) {
                System.out.println(numbers[i]+ " is appropriate");
                sum += numbers[i];
            } else if (numbers[i] < 10 || numbers[i] > 20) {
                System.out.println(numbers[i]+" is inappropriate");
            } else {
                System.out.println("invalid variables");
            }
        }
        System.out.println("sum of all appropriate values ="+ sum);
    }
}
