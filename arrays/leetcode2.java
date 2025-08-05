public class leetcode2 {

       public String gcdOfStrings(String str1, String str2) {
        
        if(!(str1+str2).equals(str2+str1)){
            return "";
        }
        int gcdLength=gcd(str1.length(),str2.length());

        return str1.substring(gcdLength);
    }
    private int gcd(int n1,int n2){
        if(n2==0){
            return n1;
        }
         return gcd(n2,n1%n2);
    }
    public static void main(String[] args) {
        // Example usage of the class
        System.out.println("Hello, LeetCode!");

        leetcode2 solution = new leetcode2();
        String str1 = "ABCABC";
        String str2 = "ABC";
        String result = solution.gcdOfStrings(str1, str2);
        System.out.println("GCD of strings: " + result); // Output: "ABC

    }

    // Add methods and logic for solving problems here
    
    
 

}
