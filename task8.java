package classWork;

public class task8 {
    public static void main(String[] args) {
        double [] m = {21, 34, 20, 35, 12, 5, 18};
        double sum = 0;
        for(int i = 0; i<m.length; i++){
            sum += m[i];
        }double average=sum / m.length;
        int counter = 0;
        for (int i = 0; i <m.length; i++) {
            if (m[i]>average){
                counter++;
            }


        }
        System.out.println("Average = " + average);
        System.out.println("Days above average " + counter);
    }
}
