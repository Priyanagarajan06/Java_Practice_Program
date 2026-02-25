import java.util.Scanner;
public class ArrayNoAdd{
public void array(){
int a[]= new int[5];
a=new int[6];
Scanner sc = new Scanner(System.in);


for(int i =0; i<a.length; i++){
a[i]=sc.nextInt();
}
for(int j =0; j<a.length; j++){
System.out.print(a[j]+" ");
}
}


public static void main(String[] args){
ArrayNoAdd obj = new ArrayNoAdd();
obj.array();

}
}