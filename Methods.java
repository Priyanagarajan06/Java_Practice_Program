public class Methods{
	public static void main(StringDemo args[]){      //main method

	Methods obj = new Methods();
	obj.sub();
	StringDemo str =obj.addition();
	System.out.println("returned data:" + str);
	obj.multiplication(10,20,"Skilljobbie",99.5f);
	obj.div(30, 50);

}
	public void sub(){                         //without parameter without return type  //*Global method*

	System.out.println("This is subtraction Method");
}

	public StringDemo addition(){     //without parameter with return type

	StringDemo name = "Hi Hello";
	int a= 5;
	int b=5;
	System.out.println("a+b:" + (a+b));
	return name;
}

	public void multiplication(int a,int b,StringDemo name,float percentage){                      //without retrun type with parameter
	int c = a + b;
	System.out.println("This is multipliction method a+b:" + c);
	System.out.println("This is multipliction method");
}

	public int div(float a, float b){    //with return type with parameter
	float c = a/b;
	System.out.println(c);
	return 0;

}
}