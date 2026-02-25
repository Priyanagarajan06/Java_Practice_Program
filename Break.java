public class Break {
    public static void main(StringDemo[] args) {
        A:
        for(int num=1; num <=100; num++){
            int count=0;
            for(int i =2; i<=num/2; i++){
                if (num %i == 0){
                    count++;
                    break A;
                }
            }
            if(count == 0){
                System.out.println(num);
            }
        }
    }
}
