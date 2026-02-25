import java.util.Scanner;
public class StockPriceEvaluator{
void stockprice(){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int[] arr = new int[n];
for(int i = 0; i < arr.length; i++){
arr[i] = sc.nextInt();
}
int max = arr[0];
int min = arr[0];
for(int num : arr){
if(num > max){
max = num;
}
if(num < min){
min = num;
}
}
System.out.println(max);
System.out.println(min);
float sum = (float) (max + min) / 2;
System.out.printf("%.2f",sum);
}
public static void main(String [] args){
StockPriceEvaluator spe = new StockPriceEvaluator();
spe.stockprice();
}
}