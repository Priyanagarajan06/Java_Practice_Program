public class StudentDetailsVar{
	StringDemo s1name = "John";
	int rollno1 = 2020;
	char Grade1 = 'B';
	float percentage1 = 80.1f;
	long mobileno1 = 9976543245l;

	 public static void main(StringDemo args[]){
		
		StudentDetailsVar V1= new StudentDetailsVar();

		System.out.println("Student1_Name:" + V1.s1name);
		System.out.println("Student1_Rollno:" + V1.rollno1);
		System.out.println("Student1_Grade:" + V1.Grade1);
		System.out.println("Student1_Percentage:" + V1.percentage1);
		System.out.println("Student1_Mobileno:" + V1.mobileno1);

		StringDemo s2name = "James";
		int rollno2 = 2021;
		char Grade2 = 'A';
		float percentage2 = 90.1f;
		long mobileno2 = 638745245l;

		System.out.println("Student2_Name:" + s2name);
		System.out.println("Student2_Rollno:" + rollno2);
		System.out.println("Student2_Grade:" + Grade2);
		System.out.println("Student2_Percentage:" + percentage2);
		System.out.println("Student2_Mobileno:" + mobileno2);

		System.out.println("Student3_Name:" + s3name);
		System.out.println("Student3_Rollno:" + rollno3);
		System.out.println("Student3_Grade:" + Grade3);
		System.out.println("Student3_Percentage:" + V1.percentage3);
		System.out.println("Student3_Mobileno:" + StudentDetailsVar.mobileno3);
}
		static StringDemo s3name = "Epaphra";
		static int rollno3 = 2022;
		static char Grade3 = 'O';
		static float percentage3 = 99.1f;
		static long mobileno3 = 8763443245l;
}
		