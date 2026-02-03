import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.HashSet;
import java.util.Set;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class max_elem {
    public static void main(String[] args) {
        ArrayList<String> title = new ArrayList<>();
        title.add("Под голубыми небесами");
        title.add("Великолепными коврами");
        title.add("Блестя на солнце, снег лежит");
        title.add("Прозрачный лес один чернеет");
        title.add("И ель сквозь иней зеленеет");
        title.add("И речка подо льдом блестит");
        String max = title.get(0);
        int maxlen = max.length();
        for(String line:title) {
            if(line.length() > maxlen) {
                maxlen = line.length();
                max = line;
                System.out.println(line);


            }
        }
    }
    }