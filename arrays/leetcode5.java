public class leetcode5 {
    public String reverseVowels(String s) {
    
        char c[]=s.toCharArray();
        int i=0;
        int j=c.length-1;
        while(i<j){
            if(isVowel(c[i]) && isVowel(c[j])){
                char temp=c[i];
                c[i]=c[j];
                c[j]=temp;
                i++;
                j--;
            }
            if(!isVowel(c[i]))i++;
            if(!isVowel(c[j]))j--;

        }
        return new String(c);
        
    }
    public boolean isVowel(char c){
        if(c=='a'|| c=='e'|| c=='i'|| c=='o'|| c=='u'|| c=='A'|| c=='E'|| c=='I'|| c=='O'|| c=='U' ){
            return true;
        }
        else return false;
    }
    public static void main(String[] args) {
        leetcode5 solution = new leetcode5();
        String s = "hello";
        String result = solution.reverseVowels(s);
        System.out.println("Reversed vowels: " + result);
    }
    
}
