import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class even_length {
    public static void main(String[] args){
        ArrayList<String> names = new ArrayList<>();
        names.add("Artem");
        names.add("Atai");
        names.add("Beka");
        names.add("Alice");
        names.add("Max");
        names.add("Nina");
        for( int i = names.size() - 1; i >= 0; i--){
            if(names.get(i).length() % 2 == 0){
                names.remove(i);
                System.out.println(names);

            }
        }

    }
}
