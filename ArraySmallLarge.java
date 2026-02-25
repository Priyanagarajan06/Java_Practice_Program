import java.util.Scanner;
public class ArraySmallLarge{
public int array(){
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int a[] = new int[n];
	for (int i = 0; i < n; i++) {
		a[i] = sc.nextInt();
	}
	int large = a[0];
	int small = a[0];
	for (int i = 1; i < a.length; i++) {
		if (a[i] > large) {
			large = a[i];
		}
		if (a[i] < small) {
			small = a[i];
		}
	}
	System.out.println("Largest: " + large);
	System.out.println("Smallest: " + small);
	return large;
}
public static void main(String [] args){
ArraySmallLarge obj = new ArraySmallLarge();
obj.array();

}
}
