import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class paritition {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(8);
        numbers.add(3);
        numbers.add(5);
        numbers.add(4);
        numbers.add(7);
        numbers.add(6);
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();
        for(int number:numbers){
            if(number % 2 == 0) {
                even.add(number);
            }   else {
                odd.add(number);

                }
            }
        System.out.println("Even " + even);
        System.out.println("odd " + odd);
        }


    }
