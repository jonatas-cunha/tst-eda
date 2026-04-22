import java.util.Scanner;
import java.util.Arrays;

class InsertionSortRecursivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] strings = sc.nextLine().split(" ");
        int[] valores = new int[strings.length];
        for (int i = 0; i < valores.length; i++) {
            valores[i] = Integer.parseInt(strings[i]);
        }
        
        insertionSortRecursivo(valores, valores.length);

    }

    private static void insertionSortRecursivo(int[] arr, int n) {
        if (n <= 1) {
            return;
        }
        
        insertionSortRecursivo(arr, n - 1);

        for (int i = 0; i < n; i++) {
            int j = n - 1;
            while (j > 0 && arr[j] < arr[j - 1]) {
                int aux = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = aux;
                j--;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
