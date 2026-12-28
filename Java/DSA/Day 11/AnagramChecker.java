import java.util.HashMap;
import java.util.Map;

public class AnagramChecker {
    public static void main(String[] args) {
        String s = "ulalalalalalaulalalalalalaz";
        // String t = "uwlslagjalgjeoifjlkdjgjaogiajgkjijgjalguoaulalalalalalaulalalalalalaulalalalalalaulalalalalala";
        String t = "ulalalalalalaulalalalalalaz";
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0 ; i< s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        
        
        for(char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) - 1);
        }

        for(Map.Entry<Character, Integer> x : map.entrySet()){

            // if(x.getValue() > 0){
            //     System.out.println("it is not anagram");
                System.out.println(x.getKey()+" "+x.getValue());
            // }
        }
    }
}
