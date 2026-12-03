class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();

        for (int number : nums){
            counts.put(number, counts.getOrDefault(number, 0) + 1);
        }

        List<Integer> unique = new ArrayList<>(counts.keySet());

        unique.sort((a,b) -> counts.get(b) - counts.get(a));

        int[] answer = new int[k];

        for(int i = 0; i < k; i++){
            answer[i] = unique.get(i);
        }

        return answer;
    }
}
