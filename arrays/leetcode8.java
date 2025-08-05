
public class leetcode8 {
    
    public boolean increasingTriplet(int[] nums) {
        
    int nums_i= Integer.MAX_VALUE;
    int nums_j= Integer.MAX_VALUE;

    for(int i: nums) {
        if(i <= nums_i) {
            nums_i = i; // Update the first number
        } else if(i <= nums_j) {
            nums_j = i; // Update the second number
        } else {
            return true; // Found a third number greater than both
        }
    }
    return false; // No increasing triplet found    
        
    }

    public static void main(String[] args) {
        
        leetcode8 solution = new leetcode8();
        int[] nums = {2,1,5,0,4,6};
        boolean result = solution.increasingTriplet(nums);
        System.out.print("Increasing triplet exists: " + result);
        System.out.println();
    }
}
