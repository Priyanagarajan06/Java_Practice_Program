import java.util.Scanner;
public class MaxElement{
void maxarray(){
int a[]= {5,6,8,9,2};
int max =a[0];
int min = a[0];
for(int n : a){
if(n>max){
max = n;
}
else{
min = n;
}
}
System.out.println(max);
System.out.println(min);
}
public static void main(String [] args){
MaxElement me = new MaxElement();
me.maxarray();
}
}