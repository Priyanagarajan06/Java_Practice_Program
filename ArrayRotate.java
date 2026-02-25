import java.util.Scanner;
public class ArrayRotate{
public void arrayrotate(){
int a[] = {1,2,3,4,5};
Scanner sc = new Scanner(System.in);
int count = sc.nextInt();
int b = a.length-count;
for(int i=b; i<a.length; i++){
System.out.println(a[i]);
}
for(int i=0; i<b; i++){
System.out.println(a[i]);
}
}
public static void main(String [] args){
ArrayRotate ar = new ArrayRotate();
ar.arrayrotate();
}
}