import java.util.HashMap;

public class Task13 {
    public static void main(String[] args) {
        String text = "Karakol";
        HashMap<Character, Integer> charCount = new HashMap<>();
        
        for(int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if(charCount.containsKey(c)) {
                charCount.put(c, charCount.get(c) + 1);
            } else {
                charCount.put(c, 1);
            }
        }
        
        System.out.println("Character frequencies in 'Karakol':");
        System.out.println(charCount);
    }
}
