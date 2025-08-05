public class leetcode7 {
    
     public int[] productExceptSelf(int[] nums) {
        
        int n=nums.length;
        int[] result=new int[n];
        int[] rightProducts=new int[n];
        int[] leftProducts= new int[n];

        leftProducts[0]=1;
        for(int i=1;i<leftProducts.length;i++){
            leftProducts[i]=nums[i-1]* leftProducts[i-1];
        }
        
        rightProducts[n-1]=1;
        for(int i=rightProducts.length-2;i>=0;i--){
            rightProducts[i]=nums[i+1]* rightProducts[i+1];
        }
        
        for(int i=0;i<result.length;i++){
            result[i]=rightProducts[i]* leftProducts[i];
        }
        return result;
        
    }

    public static void main(String[] args) {

        leetcode7 solution = new leetcode7();
        int[] nums = {1, 2, 3, 4};
        int[] result = solution.productExceptSelf(nums);
        System.out.print("Product except self: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
        System.out.println();

    }

    
}
