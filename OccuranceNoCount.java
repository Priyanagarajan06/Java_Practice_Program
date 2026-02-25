import java.util.Scanner;
public class OccuranceNoCount {
int[] numbers = {1, 2, 3, 4, 5, 1, 2, 3, 1};
public int countOccurrences(int target) {
int count = 0;
for (int number : numbers) {
if (number == target) {
count++;
}
}
return count;
}
public static void main(String[] args) {
OccuranceNoCount occurrenceCounter = new OccuranceNoCount();
Scanner sc = new Scanner(System.in);
System.out.print("Enter the number to count: ");
int target = sc.nextInt();
int count = occurrenceCounter.countOccurrences(target);
System.out.println("The number " + target + " occurs " + count + " times in the array");
sc.close();
}
}
