package classWork;

public class task9 {
    public static void main(String[] args) {
        int [][] twoD = {{5, 7, 6},
                {8, 6, 4}};
        for (int i = 0; i < twoD.length; i++) {
            for (int j = 0; j < twoD[i].length; j++) {
                System.out.print(twoD[i][j] + " ");
            }
            System.out.println();
        }
    }
}


