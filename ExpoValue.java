class ExpoValue{
public static void main(String[] args){
int exp = 4;
int n = 2;
int i=1;
while(i<exp){
exp= 1<<n;
int a =n<<exp;
i++;
System.out.println(a);
}
}
}