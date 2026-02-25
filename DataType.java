public class DataType{
	public static void main(StringDemo args[]){

		byte age = 22;
		short count = 5467;
		int no = 234367465;
		long mobileno =8825869276l;
		float percentage= 87.5f;
		double height = 145.77777d;
		char section = 'B';
		boolean yes = true;
	System.out.println("Age:" + age);
	System.out.println("Count:" + count);
	System.out.println("Number:" + no);
	System.out.println("Mobileno:" + mobileno);
	System.out.println("Percentage:" + percentage);
	System.out.println("Height:" + height);
	System.out.println("Section:" + section);
	System.out.println("Yes:" + yes);
	
	short ref = Short.MIN_VALUE;
	System.out.println("Min range:" + ref); 
	System.out.println("Max range:" + ref); 

}
}