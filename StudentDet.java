import java.util.Scanner;
public class StudentDet{
String []name =new String[3];
int []rollno = new int[3];
int[] mark = new int[3];
public void std(){
Scanner sc = new Scanner(System.in);
for(int i=0; i<3;i++){
name[i] = sc.next();
rollno[i] = sc.nextInt();
mark[i] = sc.nextInt();
}
}
public void dis(){
for(int i=0;i<3;i++){
System.out.println("name:"+ name[i]);
System.out.println("rollno:"+ rollno[i]);
System.out.println("mark:"+ mark[i]);
}
}
public static void main(String [] args){
StudentDet obj = new StudentDet();
obj.std();
obj.dis();
}
}