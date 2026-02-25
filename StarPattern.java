import java.util.Scanner;
class StarPattern {

public void pattern(){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int i = 1;
while(i<=(n-1)){
int j=1;
while(j<=n){
System.out.println(" ");
j++;
System.out.print("*");
}
while(j<=n){
System.out.print("*");
j++;
}
i++;




}
public static void main(String[] args) {
StarPattern star= new StarPattern();
star.pattern();                   

}
}