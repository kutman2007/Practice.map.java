import java.util.HashMap;

public class Task12 {
    public static void main(String[] args) {
        String text = "Java and JavaScript not same bro";
        String[] words = text.toLowerCase().split(" ");
        
        HashMap<String, Integer> wordCount = new HashMap<>();
        
        for(String word : words) {
            if(wordCount.containsKey(word)) {
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                wordCount.put(word, 1);
            }
        }
        
        System.out.println("word frequencies:");
        System.out.println(wordCount);
    }
}