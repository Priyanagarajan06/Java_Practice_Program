import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();
        float tax_rate = 0;
        int dependents = sc.nextInt();
        if (income <= 80000) {
            if (dependents > 0) {
                tax_rate = (int)(income * 0.30);
                System.out.println(tax_rate);
            } else if (dependents > 1) {
                tax_rate = (int)(income * 0.20);
                System.out.println(tax_rate);
            }
            
        } else if (income >= 80000) {
            if (dependents > 0) {
                tax_rate = (int)(income * 0.10);
            }
        } 
System.out.println(tax_rate);
        
    }
}
