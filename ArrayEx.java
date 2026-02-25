import java.util.stream.*;
public class ArrayEx {
    public static void main(String[] args) {
        String [] players = new String[5];
        players[0] = "Dhoni";
        players[1] = "Sachinn";
        players[2] = "Jaddu";
        players[3] = "Virat";
        players[4] = "KL Rahul";
        System.out.println(players[4]);
        for(int i=0; i< players.length; i++){
            System.out.println(players[i]);
        }
        for (String string : players) {
            System.out.println(string);
        }
        Stream.of(players).forEach(p -> System.out.println(p));

        int [] salary = {40000,200000,80000,85000,500000};
        System.out.println(salary[3]);
    }
}
