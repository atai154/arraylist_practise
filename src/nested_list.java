import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class nested_list {
    public static void main(String[] args){
        ArrayList<String> departments = new ArrayList<>();
        departments.add("Technology");
        departments.add("Accounting");
        departments.add("Events");
        ArrayList<String> names = new ArrayList<>();
        names.add("Max");
        names.add("Aigul");
        names.add("Beka");
        ArrayList<String> nested = new ArrayList<>();
        nested.addAll(departments);
        nested.addAll(names);
        System.out.println(nested);



    }
}
