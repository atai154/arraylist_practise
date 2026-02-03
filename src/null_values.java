import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class null_values {
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("John");
        students.add("Max");
        students.add(null);
        students.add("Beka");
        students.add(null);
        for(int i = students.size() - 1; i >= 0; i--){
            if(students.get(i) == null){
                students.remove(i);
            }
        }
        System.out.println(students);
    }
}
