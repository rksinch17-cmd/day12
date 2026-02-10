import java.util.HashMap;

public class Cw6 {
    public static void main(String[] args) {
        String input = "swiss";
        
        // Step 1: Count occurrences of each character
        HashMap<Character, Integer> counts = new HashMap<>();
        
        for (char c : input.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        
        // Step 2: Find the first character with a count of 1
        boolean found = false;
        for (char c : input.toCharArray()) {
            if (counts.get(c) == 1) {
                System.out.println(c);
                found = true;
                break; // Stop at the very first one
            }
        }
        
        if (!found) {
            System.out.println("None");
        }
    }
}