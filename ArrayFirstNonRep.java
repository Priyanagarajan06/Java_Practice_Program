import java.util.Scanner;
public class ArrayFirstNonRep{
public void nonrepeating(){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int a[] = new int[n];
for(int i =0; i<a.length; i++){
a [i]= sc.nextInt();
for(int x: a){
if(b==a){
System.out.println(a[i]);
}
}
}
}
public static void main(String [] args){
ArrayFirstNonRep afnr = new ArrayFirstNonRep();
afnr.nonrepeating();
}
}