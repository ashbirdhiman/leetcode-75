public class leetcode1 {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder combined = new StringBuilder();
        int minLength = Math.min(word1.length(), word2.length());
        
        for (int i = 0; i < minLength; i++) {
            combined.append(word1.charAt(i));
            combined.append(word2.charAt(i));
        }

        if (word1.length() > word2.length()) {
            combined.append(word1.substring(minLength));
        } else if (word2.length() > word1.length()) {
            combined.append(word2.substring(minLength));
        }
        
        return combined.toString();
    }
    
    public static void main(String[] args) {
        // This is the main method where the program starts
        System.out.println("Hello, World!");
        leetcode1 main = new leetcode1();
        String result = main.mergeAlternately("abc", "12345");
        System.out.println(result);
    }

    
}
