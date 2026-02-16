import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Task22 {
    public static void main(String[] args) {
        String[] words = {"apple", "banana", "apple", "orange", "banana", "apple", "kiwi", "banana", "apple"};
        HashMap<String, Integer> freqMap = new HashMap<>();
        
        // count frequencies
        for(String word : words) {
            freqMap.put(word, freqMap.getOrDefault(word, 0) + 1);
        }
        
        System.out.println("All words with frequencies: " + freqMap);
        
        // Convert 
        ArrayList<HashMap.Entry<String, Integer>> entries = new ArrayList<>(freqMap.entrySet());
        
        // Sort 
        Collections.sort(entries, new Comparator<HashMap.Entry<String, Integer>>() {
            public int compare(HashMap.Entry<String, Integer> a, HashMap.Entry<String, Integer> b) {
                return b.getValue().compareTo(a.getValue());
            }
        });
        
        // print
        System.out.println("Top 2 most frequent words:");
        for(int i = 0; i < Math.min(2, entries.size()); i++) {
            HashMap.Entry<String, Integer> entry = entries.get(i);
            System.out.println(entry.getKey() + " → " + entry.getValue() + " times");
        }
    }
}