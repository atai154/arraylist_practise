import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class replace_length {
    public static void main(String[] args){
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("orange");
        fruits.add("strawberry");
        fruits.add("pineapple");
        ArrayList<Integer> chars = new ArrayList<>();
        for(String fruit: fruits){
            int length = fruit.length();
            chars.add(length);
        }
        System.out.println(chars);

    }
}
