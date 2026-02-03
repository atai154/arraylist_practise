import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class replace_vowels {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("John");
        students.add(null);
        students.add("Alice");
        students.add(null);
        students.add("Bob");
        for (int i = students.size() - 1; i >= 0; i--) {
            if (students.get(i) == null) {
                students.remove(i);
            }
        }

        System.out.println(students);

    }
}