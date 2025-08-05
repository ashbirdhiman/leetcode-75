
public class leetcode9 {


     public int compress(char[] chars) {

        int start = 0; // Pointer to place the next character or count
        int index=0;
        while(start<chars.length){
            int end=start;
            while(end<chars.length && chars[end]==chars[start]){
                end++;
            }
            chars[index++]=chars[start];
            if(end-start>1){
                for(char c: Integer.toString(end-start).toCharArray()){
                    chars[index++]=c;
                }
            }

        }
        return index;

    }

    public static void main(String[] args) {
     
        leetcode9 solution = new leetcode9();
        char[] chars = {'a','a','b','b','c','c','c'};
        int result = solution.compress(chars);
        System.out.print("Compressed length: " + result);
        System.out.println();
    }

}
