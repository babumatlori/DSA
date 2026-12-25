import java.util.HashMap;

public class CharacterHashMap {
    public static void main(String[] args) {
        String s = "abaabcdcesd";

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            map.put(ch,map.getOrDefault(ch,0) + 1);
        }
        for(int key : map.keySet())
        System.out.println(key + "--> " + map);
    }
}
