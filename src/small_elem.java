import java.util.ArrayList;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class small_elem {
    public static void main(String[] args){
        ArrayList<String> songs = new ArrayList<>();
        songs.add("Attention");
        songs.add("oui");
        songs.add("My ordinary life");
        songs.add("The Night We Met");
        songs.add("Solo");
            String smallest = songs.get(0);
            for(String song:songs){
                    if(song.length() < smallest.length()){
                        smallest = song;
                        System.out.println(song);

                    }
        }
    }
}
