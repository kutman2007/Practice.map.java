import java.util.HashMap;

public class Task15 {
    public static void main(String[] args) {
        String text = "swiss";
        HashMap<Character, Integer> charCount = new HashMap<>();
        
        // count frequencies
        for(int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }
        
        // Find 
        Character result = null;
        for(int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if(charCount.get(c) == 1) {
                result = c;
                break;
            }
        }
        
        if(result != null) {
            System.out.println("First non-repeating character: " + result);
        } else {
            System.out.println("None");
        }
    }
}