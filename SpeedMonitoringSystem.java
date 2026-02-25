import java.util.Scanner;
public class SpeedMonitoringSystem{
public static void main(String [] args){
try (Scanner sc = new Scanner(System.in)) {
int n = sc.nextInt();
if(n==0){
System.out.println("Oops!start the car");
}
else if(n<=0){
System.out.println("Oops!  Fuel is too low ");
}
else if(n<70){
System.out.println("You are driving safely. keep it up");
} 
else if(n>=70 && n<100){
System.out.println("You are speeding !you will receive a ticket");
}
else if(n>=200){
System.out.println("Invalid");
}
}
}
}