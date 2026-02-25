import java.util.Scanner;
public class SecurityKey{
void securitykey(){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int count =0;
while(n>0){
int a = n%10;
n/=10;
if(a==n){
count++;
}
System.out.println(count);
}
public static void main(String [] args){
SecurityKey sk = new SecurityKey();
sk.securitykey();
}
}