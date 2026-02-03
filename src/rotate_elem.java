import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class rotate_elem {
    public static void main(String[] args){
        ArrayList<String> days = new ArrayList<>();
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");
        days.lastIndexOf("Sunday");
        days.remove(6);
        days.add(0, "Sunday");
        days.lastIndexOf("Saturday");
        days.remove(6);
        days.add(0, "Saturday");
        System.out.println(days);
    }
}
