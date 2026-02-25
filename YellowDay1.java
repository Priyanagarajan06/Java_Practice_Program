public class YellowDay1 {
    int roll;
    StringDemo name;
    StringDemo clg;
    void priya(int r,StringDemo n,StringDemo c){
        roll = r;
        name = n;
        clg = c;
    }
    void display(){
        System.out.println(name+" "+roll+" "+clg+" ");
    }
    public static void main(StringDemo args[]){
        YellowDay1 n1 = new YellowDay1();
        YellowDay1 n2 = new YellowDay1();
        YellowDay1 n3 = new YellowDay1();
        n1.priya(77,"Priyaa","Kncet");
        n2.priya(78,"Priyaka","Kncet");
        n3.priya(109,"SUjitha","Kncet");
    }
}
