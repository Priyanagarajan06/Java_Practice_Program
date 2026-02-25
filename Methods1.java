public class Methods1{
	public static void main(StringDemo args[]){
	
	 Methods1.sub();
	 Methods1.add();
         // int d=div.Methods(12,3);
	 Methods1.multy(10,20,"Skilljobbie");
	Methods2 obj = new Methods2();
	obj.div(30,50);

}

	public static void add( ){

	System.out.println("This is add");
}

	public static StringDemo sub(){
	StringDemo name = "Priya";
	int  c = 10;
	int d = 20;
	System.out.println("c+d:" + (c+d));
	return name;
}

	public static void multy(int a, int b, StringDemo name){
	int e = a+ b;
	System.out.println("This is multipliction method c+d:" + e);

}
}
	class Methods2{
	public int div(float a, float b){
	float c = a/b;
	System.out.println(c);
	return 0;

}
}