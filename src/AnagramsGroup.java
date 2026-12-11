import java.util.*;

public class AnagramsGroup {

    public static void main(String[] args) {


        System.out.println("Testing");
    }

    List<List<String>> groupAnagrams(String[] words) {
        HashMap<String, List<String>> groups = new HashMap<>();

        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            // if groups doesn't have this key yet, put a new empty list
            if (!groups.containsKey(key)) {


                groups.put(key, new ArrayList<>());

            }

            groups.get(key).add(word);


        }
        return new ArrayList<>(groups.values());
    }
}
        
