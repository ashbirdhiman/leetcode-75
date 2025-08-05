public class leetcode4 {
    
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        
        int count=0;
        for (int i = 0; i < flowerbed.length; i++) {
            if (flowerbed[i] == 0 && 
                (i == 0 || flowerbed[i - 1] == 0) && // Check if the current position is empty and the previous position is also empty
                (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)) // Check if the next position is also empty
                {
                
                flowerbed[i] = 1; // Place a flower
                count++;
            }
        }

        return count >= n;
    }

    public static void main(String[] args) {
    
        leetcode4 solution = new leetcode4();
        int[] flowerbed = {1, 0, 0, 0, 1};
        int n = 1;
        boolean result = solution.canPlaceFlowers(flowerbed, n);
        System.out.println("Can place flowers: " + result); // Output: true


    }
}
