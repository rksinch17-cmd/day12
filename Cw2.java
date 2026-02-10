public class Cw2 {
    public static void main(String[] args) {
        String input = "Was it a car or a cat I saw";
        
        
        String clean = input.replaceAll("\\s+", "").toLowerCase();
        
    
        String reverse = new StringBuilder(clean).reverse().toString();
    
        if (clean.equals(reverse)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}