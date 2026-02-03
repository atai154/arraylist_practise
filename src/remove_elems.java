import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.function.Predicate;

public class remove_elems {
    public static void main(String[] args){
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("lemon");
        fruits.add("banana");
        fruits.add("peach");
        fruits.add("banana");
        fruits.removeIf(Predicate.isEqual("banana"));
        System.out.println(fruits);


    }
}
