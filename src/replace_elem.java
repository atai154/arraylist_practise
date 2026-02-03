import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class replace_elem {
    public static void main(String[] args){
        ArrayList<String> colours = new ArrayList<>();
        colours.add("red");
        colours.add("green");
        colours.add("browm");
        colours.add("blue");
        colours.add("purple");
        for (int i = 0; i < colours.size(); i++) {
            colours.set(i, "black");
        }
        System.out.println(colours);


    }
}
