package UefaTopscorer;

import java.util.Map;
import java.util.TreeMap;

public class UefaGoals {
    public static void main(String[] args) {
        TreeMap<Integer, String> leaderboard = new TreeMap<>();
        leaderboard.put(141, "Cristiano Ronaldo");
        leaderboard.put(129, "Messi");
        leaderboard.put(105, "Lewandowski");
        leaderboard.put(90, "Benzema");
        leaderboard.put(71, "Raúl González");
        leaderboard.put(60, "Van Nistelrooy");
        leaderboard.put(59, "Shevchenko");
        leaderboard.put(57, "Müller");
        leaderboard.put(54, "Haaland");


        System.out.println("AllTimeScore");
        for (Map.Entry<Integer, String> entry : leaderboard.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        System.out.println("Lowest score: " + leaderboard.firstEntry().getKey() +
                " : " + leaderboard.firstEntry().getValue());
        System.out.println("Highest score: " + leaderboard.lastEntry().getKey() +
                " : " + leaderboard.lastEntry().getValue());



    }
}
