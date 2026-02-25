public class IfCondition{
	public static void main(StringDemo args[]){
		int mark = 90;
	if ( mark == 100){
		System.out.println("Grade: '0' ");
} else if (mark >= 99){
		System.out.println("Grade: 'A+' ");
} else if (mark >= 89){
		System.out.println("Grade: 'A' ");
} else if (mark >= 79){
		System.out.println("Grade: 'B' ");
} else if (mark >= 69){
		System.out.println("Grade: 'B+' ");
} else if (mark >= 59){
		System.out.println("Grade: 'C' ");
} else {
		System.out.println("Grade: 'F' ");
}
}
}

/*
import java.util.Scanner;

public class IfCondition{

	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the Mark: ");
		int mark = input.nextInt();
	if ( mark == 100){
		System.out.println(" Grade : 'O' ");
}	else if(( 80 >= mark || mark <= 99)) {              //80 to 99
		System.out.println(" Grade : 'A+' ");
}	else if(( 70 >= mark || mark > 80)) {		//60 to 79
		System.out.println("Grade : 'A' ");
}	else if((60 >= mark || mark > 70)) {		//50 to 49
		System.out.println(" Grade : 'B+' ");
}	else{
		System.out.println(" Grade : 'F' ");
}
	input.close();
}
}
*/