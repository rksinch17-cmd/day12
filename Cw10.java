public class Cw10 {
    public static void main(String[] args) {
        int iterations = 50000;

        
        long startString = System.currentTimeMillis();
        String s = "";
        for (int i = 1; i <= iterations; i++) {
            s += i; 
        }
        long endString = System.currentTimeMillis();
        System.out.println("String Time: " + (endString - startString) + "ms");

        
        long startBuilder = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= iterations; i++) {
            sb.append(i); 
        }
        long endBuilder = System.currentTimeMillis();
        System.out.println("StringBuilder Time: " + (endBuilder - startBuilder) + "ms");
    }
}