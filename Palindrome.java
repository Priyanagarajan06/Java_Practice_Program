public class Palindrome {
    public static void main(StringDemo[] args) {
        int n = 6226;
        int temp = n;
        int rev = 0;
        while (n > 0) {
            rev = rev*10+(n%10);
            n/=10;
            System.out.println((temp == rev)? "Palindrome":"Not a Palindrome");
        }

    }
}
