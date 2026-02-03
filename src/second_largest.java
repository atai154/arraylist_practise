import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class second_largest {
    public static void main(String[] args){
        ArrayList<String> titles = new ArrayList<>();
        titles.add("Под голубыми небесами");
        titles.add("Великолепными коврами");
        titles.add("Блестя на солнце, снег лежит");
        titles.add("Прозрачный лес один чернеет");
        titles.add("И ель сквозь иней зеленеет");
        titles.add("И речка подо льдом блестит");
        String first = titles.get(0);
        String second = titles.get(0);
        int largest = first.length();
        int largest2 = 0;
        for(String str:titles ){
            int len = str.length();
            if(len > largest){
                second = first;
                largest2 = largest;
                first = str;
                largest = len;
            } else if(len > largest2 && !str.equals(first)){
                second = str;
                largest2 = len;
            }
        }
        System.out.println(second);

    }
}
