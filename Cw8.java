public class Cw8 {
    public static void main(String[] args) {
        String input = "Java is extremely powerful";
        
        
        String[] words = input.split("\\s+"); 
        
        String longest = "";
        
        
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        
        
        System.out.println("Longest word: " + longest);
        System.out.println("Length: " + longest.length());
    }
}