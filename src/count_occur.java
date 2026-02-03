import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or


public class count_occur {
    public static void main(String[] args) {
        ArrayList<String> foods = new ArrayList<>();
        foods.add("spagetti");
        foods.add("juce");
        foods.add("pizza");
        foods.add("soup");
        foods.add("water");
        foods.add("pizza");
       int ind1 =  foods.indexOf("pizza");
       int ind2 = foods.lastIndexOf("pizza");
        int count = 0;
        for(String food:foods){
            if(food.equals("pizza")){
                count++;
            }
        }System.out.println(count);
        }
    }

