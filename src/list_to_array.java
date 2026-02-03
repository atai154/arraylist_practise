import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
public class list_to_array {
    public static void main(String[] args){
        ArrayList<String> cities = new ArrayList<>();
           cities.add("Tokyo");
           cities.add("Moscow");
           cities.add("Bishkek");
           cities.add("Ottawa");
           cities.add("Naryn");
           String[] arr = cities.toArray(new String[0]);
           for(String city:arr){
           System.out.println(city); }

}
}
