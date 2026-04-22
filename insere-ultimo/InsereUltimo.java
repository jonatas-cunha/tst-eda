import java.util.Scanner;
import java.util.Arrays;

class InsereUltimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] strings = sc.nextLine().split(" ");
        int[] values = new int[strings.length];
        for (int i = 0; i < strings.length; i++) {
            values[i] = Integer.parseInt(strings[i]);
        }
        
        int i = values.length - 1;
        while (i >= 1 && values[i] < values[i - 1]) {
            int aux = values[i];
            values[i] = values[i - 1];
            values[i - 1] = aux;
            i--;
        }        

        System.out.println(Arrays.toString(values));
    }
}
