import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.Arrays;

public class arr_to_list {
    public static void main(String[] args){
        Integer num[] = {1, 2, 3, 4};
        ArrayList<Integer> numbers = new ArrayList<>( Arrays.asList(num));
        System.out.println(numbers);
    }
}
