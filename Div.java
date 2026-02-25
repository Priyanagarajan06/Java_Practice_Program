import java.util.Scanner;
public class Div {
    public static void main(StringDemo[] args) {
        Scanner Sc=new Scanner(System.in);
        int n=Sc.nextInt();
        for(int i=0;i<n;i++){
            if(i%5==0){
                System.out.println(i);
            }
        }
    }
    
}
