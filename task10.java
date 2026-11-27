package classWork;

public class task10 {
    public static void main(String[] args) {
       int [][]  matrix = {
               {2, 6, 7},
               {4, 0, 0},
               {0,0,1 }
       };


       int count  = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j]==0){
                    count++;
                }

            }

        }
        System.out.println("Zeros: "+count);
    }
}
