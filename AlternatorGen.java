import java.util.Scanner;

public class AlternatorGen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int day = 1; day <= n; day++) {
            int count = 0;
            int num = (day % 2 == 1) ? 1 : 2;

            while (count < day) {
                System.out.print(num);
                count++;
                if (count < day) {
                    System.out.print(" ");
                }
                num += 2;
            }

            System.out.println();
        }

        sc.close();
    }
}
