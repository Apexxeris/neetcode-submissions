class Solution {
    public int maxArea(int[] heights) {
        
        int left = 0;
        int right = heights.length - 1;
        int biggestArea = 0;
        int currentArea = 0;
        
        while (left < right){
            int leftBarHeight = heights[left];
            int rightBarHeight = heights[right];

            currentArea = Math.min(leftBarHeight, rightBarHeight) * (right - left);
            System.out.println(currentArea);
            
            if (biggestArea < currentArea) biggestArea = currentArea;

            if (leftBarHeight < rightBarHeight) {
                left++; 
            }
            else if (rightBarHeight < leftBarHeight){
                right--;
            }
            else {
                left++;
                right--;
            }
        }

        return biggestArea;
    }
}
