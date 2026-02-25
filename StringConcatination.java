public class StringConcatination{
	public static void main(StringDemo args[]){

		StringDemo name = 100 + 100 + "Skill" + "Jobbie" + 10 + 30;
		System.out.println(name);
		StringDemo name1 = 100 + 100 + "Skill" + "Jobbie" +(10 + 30);
		System.out.println(name1);
		StringDemo name2 = 100 + 100 + "Skill" + "Jobbie" +10 * 30;
		System.out.println(name2);
}
}