class ReverseOddEven {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        //int n = sc.nextInt();
        int n = 458;
        int i = 1;
        int r = 0;
        while(i<=n){
        r = n%10;
        n/=10;
        i++;
        System.out.print(r);
        }
        
        if(r%2==0){
            System.out.println("Even no"+r);
        }
        else{
            
        }
        
        
        
        
        
    }
}