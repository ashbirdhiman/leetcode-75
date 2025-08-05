import java.util.ArrayList;
import java.util.List;

public class leetcode3 {
    
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        
       int maxCandies = 0;
        for (int candy : candies) {
            maxCandies = Math.max(maxCandies, candy);
        }
        
        List<Boolean> result = new ArrayList<>();
        
        for (int candy : candies) {
            if (candy + extraCandies >= maxCandies) {
                result.add(true);
            } else {
                result.add(false);
            }
        }
        
        return result;
    }

    public static void main(String[] args) {
        leetcode3 solution = new leetcode3();
        int[] candies = {2, 3, 5, 1, 3};
        int extraCandies = 3;
        List<Boolean> result = solution.kidsWithCandies(candies, extraCandies);
        System.out.println("Kids with candies: " + result);
    }

}
