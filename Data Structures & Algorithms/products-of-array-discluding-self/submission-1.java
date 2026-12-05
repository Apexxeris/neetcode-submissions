class Solution {
    public int[] productExceptSelf(int[] nums) {

        int leftProduct = 1;
        int rightProduct = 1;

        int[] output = new int[nums.length];

        
        for (int i = nums.length - 1; i >= 0; i--){

            rightProduct *= nums[i];

        }

        for (int i = 0; i < nums.length; i++){

         
            

            
            if (rightProduct != 0){
                rightProduct /= nums[i];
            }

            if (nums[i] == 0){
                rightProduct = 1;
                for (int j = nums.length - 1; j > i; j--){

                    rightProduct *= nums[j];

                }
            }

            output[i] = rightProduct * leftProduct;

            leftProduct *= nums[i];

        }

        return output;

    }
}  
