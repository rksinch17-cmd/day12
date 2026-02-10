public class Cw7 {
    public static void main(String[] args) {
        String input = "aaabbcccc";
        StringBuilder compressed = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            int count = 1;
            
            // Count consecutive occurrences of the same character
            while (i + 1 < input.length() && input.charAt(i) == input.charAt(i + 1)) {
                count++;
                i++;
            }

            compressed.append(input.charAt(i));
            
            // Only add the number if the count is > 1
            if (count > 1) {
                compressed.append(count);
            }
        }

        System.out.println(compressed.toString());
    }
}