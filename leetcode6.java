public class leetcode6 {
    

    public String reverseWords(String s) {
        
        String[] words =s.trim().split(" ");

        for(String word:words){
            System.out.println(word);
        }
        StringBuilder reversed = new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
            reversed.append(words[i]);
            if(i>0)reversed.append(" ");
        }
        return reversed.toString();

    }

    public static void main(String[] args) {
        leetcode6 solution = new leetcode6();
        String s = "the sky is blue";
        String result = solution.reverseWords(s);
        System.out.println("Reversed words: " + result);
    }
}
