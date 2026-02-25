public class Biggestfactor {
    public static void main (String[] args){
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    for (int i =num; i > 0; i++){
        if(num%i==0){
            System.out.println(i);
            break;
        }
    }
    
}
}
if (biggestFactor > 0) {
    System.out.println("The biggest factor of " + num + " is: " + biggestFactor);
} else {
    System.out.println("No factors found for " + num);
}

sc.close(); // Close the scanner
