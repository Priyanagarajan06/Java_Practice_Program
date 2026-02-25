public class PalindromTrueFalse {
    public static void main(String[] args) {
        int num = 12321;
        boolean isPalindrome = true;
        int length = int.length();
        
        for (int i = 0; i < length / 2; i++) {
            //if (str.charAt(i) != int.charAt(length - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        
        System.out.println("Is the string \"" + str + "\" a palindrome? " + isPalindrome);
    }
    
}
