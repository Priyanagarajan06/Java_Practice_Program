//import java.util.Random;
public class RandomDemo{
public static void main (String [] args){
Random rd = new Random();
int n =0;
while(n!=5){
n = rd.nextInt(10);
System.out.println(n);
}
}
}