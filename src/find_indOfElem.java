import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
public class find_indOfElem {
    public static void main(String[] args){
        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("roses");
        flowers.add("landishy");
        flowers.add("romashki");
        flowers.add("roses");
        flowers.add("tulpani");
      int ind1 =  flowers.indexOf("roses");
      int ind2 = flowers.lastIndexOf("roses");
        System.out.print(ind1 + "\n" + ind2);
    }
}
