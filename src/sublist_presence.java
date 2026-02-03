import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class sublist_presence {
    public static void main(String[] args){
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Football");
        sports.add("basketball");
        sports.add("swimming");
        sports.add("Tennis");
        sports.add("volleyball");
        ArrayList<String> mini = new ArrayList<>();
        mini.add("Football");
        mini.add("Tennis");
        boolean res1 = sports.containsAll(mini);
        System.out.println(res1);
        }
    }

