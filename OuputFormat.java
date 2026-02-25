import java.io.*;
import java.util.*;

public class OuputFormat {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String m = sc.nextLine();
        int n = sc.nextInt();
        
        System.out.printf("%s %15d\n" ,m, n);
        System.out.printf("%s %15d\n" ,m, n);
        System.out.printf("%s %15d\n" ,m, n);
        sc.close();
    }
}