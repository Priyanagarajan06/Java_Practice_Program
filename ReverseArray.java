//import java.util.Scanner;
public class ReverseArray{
void revarray(){
int a [] = {4,6,3,8,6};
for(int i=a.length-1;i>=0;i++){
System.out.print(a[i]);
}
}
public static void main(String [] args){
ReverseArray ra =  new ReverseArray();
ra.revarray();
}
}