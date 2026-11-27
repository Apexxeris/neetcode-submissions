class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams = new HashMap<>();

        for (String word : strs){
            int[] characters = new int[26];
            for (int i = 0; i < word.length(); i++){
                characters[word.charAt(i) - 'a']++;
            }

            String chars = Arrays.toString(characters);

            anagrams.computeIfAbsent(chars, k -> new ArrayList<>()).add(word);
        }


        return new ArrayList<>(anagrams.values());   
    }
}
