package classWork;

public class task4{
    public static void main(String[] args) {
        int[] n ={2, 5, 8, 9, 7, 56, 67};
        int minIndex = 0;
        for (int i = 1; i < n.length; i++) {
            if (n[i] < n[minIndex]) {
                minIndex = i;
            }
        }

        System.out.println("Минимальный элемент: " + n[minIndex]);
        System.out.println("Его индекс: " + minIndex);

        }
    }

