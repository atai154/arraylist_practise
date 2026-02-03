import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class find_com_elem {
    public static void main(String[] args) {
        ArrayList<String> countries1 = new ArrayList<>();
        countries1.add("Russia");
        countries1.add("Uzbekistan");
        countries1.add("Kazakhstan");
        countries1.add("Kyrgyzstan");
        ArrayList<String> countries2 = new ArrayList<>();
        countries2.add("USA");
        countries2.add("Russia");
        countries2.add("Ottawa");
        countries2.add("Egypt");
        for (String country : countries1) {
            if (countries2.contains(country)) {
                System.out.println(country);
            }
        }
    }
}
