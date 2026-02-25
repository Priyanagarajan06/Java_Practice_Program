import java.util.Scanner;
public class LoanApprovalSystem{
public static void main(String []args){
Scanner sc = new Scanner(System.in);
int creditScore = sc.nextInt();
float income = sc.nextFloat();
int Debt = sc.nextInt();
float loanAmount = sc.nextFloat();
float dti = (Debt/income) * 100;
if(dti >= 40/100){
System.out.println("The loan is denied due to high debt");
}
//else if(creditScore >= 750){
//System.out.println("The loan is approved");
//}
else if(creditScore >= 750){
System.out.println("The loan is approved with standard");
}ch
else if(creditScore < 700){
System.out.println("The loan is denied");
}

else if(loanAmount >50/100){
System.out.println("the loan is denied due to high loan amount");
}

}
}