import java.util.Scanner;
public class GuessQuestGame {
public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
int secNo = sc.nextInt();
int n = sc.nextInt();
if (n == 0) {
System.out.println("Sorry, you’ve no tries to search. The number was " + secNo + ".");
return;
}
int[] guesses = new int[n];
for (int i = 0; i < n; i++) {
guesses[i] = sc.nextInt();
}
boolean guessCorrect = false;
for (int i = 0; i < Math.min(n, 10); i++) {
int guess = guesses[i];
if (guess < secNo) {
System.out.println("Too low, try again:");
}
else if (guess > secNo) {
System.out.println("Too high, try again:");
}
else {
System.out.println("Congratulations! You guessed the number!");
guessCorrect = true;
break;
}
}
if (!guessCorrect&& n > 0 && n <= 10) {
System.out.println("Sorry, you’ve used all your tries. The number was " + secNo + ".");
}
else if (!guessCorrect && n > 10) {
System.out.println("Sorry, you’ve used all your tries. The number was " + secNo + ".");
}
sc.close();
}
}
