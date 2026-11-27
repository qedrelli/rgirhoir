package classWork;

public class task6 {
    public static void main(String[] args) {
        int [] a ={6, 8, 3, 5, 9 , 1,  22, 4};
        int sum =0;
        for (int i = 0; i <a.length; i++){
            if (a[i]>a[0]) {
                System.out.println(a[i] + " is greater than first");
                sum += 1;
            }else{
                System.out.println(a[i] + "is less than first");

            }
        }
        System.out.println("sum is " + sum);
    }
}
