import java.util.Scanner;
public class AddDigitToArray {
    public void array(){
        int b[] = new int[5];
        Scanner sc = new Scanner(System.in);
        int a = 6;
        int[] c = new int[b.length + 1];

        for (int i = 0; i < b.length; i++) {
            b[i] = sc.nextInt();
            c[i] = b[i];
        }
        sc.close();
        c[b.length] = a;

        for (int number : c) {
            System.out.print(number + " ");
        }
    }

    public static void main(String[] args) {
        AddDigitToArray array1 = new AddDigitToArray();
        array1.array();
    }
}
