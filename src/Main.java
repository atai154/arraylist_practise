import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.HashSet;
import java.util.Set;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
ArrayList<String> books1 = new ArrayList<>();
books1.add("raritet");
books1.add("potter");
books1.add("henry");
        ArrayList<String> books2 = new ArrayList<>();
        books2.add("kong");
        books2.add("potter");
        books2.add("greek");
        Set<String> books3 = new HashSet<>();
        books3.addAll(books1);
        books3.addAll(books2);
        System.out.println(books3);

    }
    }
