class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> runs = new HashSet<>();

        if (nums.length == 0){
            return 0;
        }

        int longestRun = 1;

        for (int number : nums){

            runs.add(number);

        }

        for (int number : nums){

            if (runs.contains(number + 1) && !runs.contains(number - 1)){

                int currentLongestRun = 1;

                int currentNumber = number;

                while (runs.contains(currentNumber + 1)){

                    currentLongestRun++;
                    currentNumber++;

                    
                    System.out.println(currentLongestRun);

                }


                if (longestRun < currentLongestRun) {
                    longestRun = currentLongestRun;
                }
                

            }

        }

        return longestRun;
    }
}
