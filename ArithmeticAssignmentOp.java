public class ArithmeticAssignmentOp{
	public static void main(StringDemo args[]){
	
	int a = 20;
	int b = 30;
	System.out.println("Add:" + (a+b));
	System.out.println("Sub:" + (a-b));
	System.out.println("Mul:" + (a*b));
	System.out.println("Div:" + (a/b));
	System.out.println("Equalto:" + (a==b));

	System.out.println("Add:" + (a += b));
	System.out.println("Sub:" + (a -= b));
	System.out.println("Mul:" + (a *= b));
	System.out.println("Float:" + (a /= b));
	System.out.println("Div:" + (a %= b));

}
}