class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> output = new ArrayList<>();
        
        for (int i = 0; i < nums.length - 2; i++){

            int left = i + 1;
            int right = nums.length - 1;

            

                while (left < right){

                    if (i != 0 && nums[i] == nums[i - 1]){
                        break;
                    }

                    

                    if (nums[left] + nums[right] + nums[i] == 0){
                        List<Integer> triplet = new ArrayList<>();
                        triplet.add(nums[left]);
                        triplet.add(nums[right]);
                        triplet.add(nums[i]);
                        output.add(triplet);
                        
                    }

                    if (nums[left] + nums[right] + nums[i] < 0){
                        left++;
                        continue;
                    }

                    if (nums[left] + nums[right] + nums[i] > 0){
                        right--;
                        continue;
                    }

                    
                    left++; 
                    right--;

                    while (nums[left] == nums[left - 1] && left < right){
                        left++;
                    }
                    
                }


            

        }
        return output;
    }
}

