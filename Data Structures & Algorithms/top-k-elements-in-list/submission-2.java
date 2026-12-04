class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();

        for (int number : nums){
            counts.put(number, counts.getOrDefault(number, 0) + 1);
        }

        List<List<Integer>> buckets = new ArrayList<>();

        for (int i = 0; i <= nums.length; i++){
            buckets.add(new ArrayList<>());
        }

        counts.forEach((key, value) -> buckets.get(value).add(key));

        int[] answers = new int[k];
        int index = 0;

        for (int i = buckets.size() - 1; i >= 0; i--){
            for (int j = 0; j < buckets.get(i).size(); j++){

                answers[index] = buckets.get(i).get(j);

                

                if (index == k - 1){
                    return answers;
                }
                index++;

            }
        }
        return answers;
    }
}
