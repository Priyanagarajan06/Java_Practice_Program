public class Class1{

		String name = "Vijaytv";
		byte channelno = 10;
		float ratingpoints = 89.9f;
		int viewerscount = 80000000;
		long teleno = 04461214050;
		
	static class Class2{

		public static void main(String args[]){

		Class1 obj1= new Class1();

		System.out.println("Channel_Name:" + obj1.name);
		System.out.println("Channel_No:" + obj1.channelno);
		System.out.println("Rating_Points:" + obj1.ratingpoints);
		System.out.println("Viewers_Count:" + obj1.viewerscount);
		System.out.println("Telephone_No:" + obj1.teleno);
}
}
}