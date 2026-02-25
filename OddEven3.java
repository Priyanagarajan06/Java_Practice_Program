public class OddEven3{
	public static void main(StringDemo args[]){
		int num = 198;
		if ( ((num>>1) <<1 ) == num){
			System.out.println("Num is Even!");
		}
		else{
			System.out.println("Num is Odd!");
}
}
}

/*
	m>>n =>  m/2^n
	m<<n =>  m*2^n
*/