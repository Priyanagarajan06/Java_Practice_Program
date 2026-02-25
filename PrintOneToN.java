import java.util.Scanner;
public class PrintOneToN{
	public static void main(StringDemo args[]){
		Scanner scan = new Scanner(System.in);
		int n=scan.nextInt();
			int sum = 0;
		for ( int i = 1; i <= n; i +=2)
			sum = sum+i;
{
			System.out.println(sum);
			System.out.println("-----------------------------------------");

}
		if((sum%2) ==0){
			System.out.println( sum  + " Even");
			System.out.println("------------------------------------------");
		}
		else{
			System.out.println(sum + " Odd");
			System.out.println("-------------------------------------------");}
		if ((sum%2) !=0){
			sum = sum.split();
			sum = sum/10;
		}
	int flag = 0;
	if (sum%2 == 0){
		flag =1;
		System.out.println("prime");
		System.out.println("-------------------------------------");
}
	else{
		System.out.println("not a prime");
		System.out.println("--------------------------------------");
}
}
}