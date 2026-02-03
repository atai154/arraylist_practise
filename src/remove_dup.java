import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
public class remove_dup {
    public static void main(String[] args){
        ArrayList<String> animals = new ArrayList<>();
        animals.add("lion");
        animals.add("tiger");
        animals.add("bull");
        animals.add("wolf");
        animals.add("wolf");
        for(int i = 0; i < animals.size(); i++){
                if(animals.get(i).contains("wolf")){
                    animals.remove(i);
                    i--;
                }
            }System.out.println(animals);
        }
        }



