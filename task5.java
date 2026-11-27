package classWork;

public class task5 {
    public static void main(String[] args) {
       int[] numbers = {3, 6, 7, 8, 1,0};
       for (int i =0; i < numbers.length; i++){
           numbers[i] += 5;
       }
       for (int n : numbers){
           System.out.println(n + " ");
       }
    }
}
