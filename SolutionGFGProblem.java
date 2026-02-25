class SolutionGFGProblem {
public static int firstDigit(int n) {
int r=0;
while(n>0){
r =n%10;
n/=10;
}
return r;
}
public static void main(String [] args){
SolutionGFGProblem s = new SolutionGFGProblem();
//int res = r;
System.out.println(s.firstDigit(s.r));
    }
}