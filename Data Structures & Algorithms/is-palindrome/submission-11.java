class Solution {
    public boolean isPalindrome(String s) {

        Set<Character> alphanumeric = new HashSet<>();
        String lettersAndNumbers = "abcdefghijklmnopqrstuvwxyz0123456789";

        for (int i = 0; i < lettersAndNumbers.length(); i++){
            alphanumeric.add(lettersAndNumbers.charAt(i));
        }

        int left = 0;
        int right = s.length() - 1;

        while (left < right){
            char l = s.charAt(left);
            char r = s.charAt(right);
            char lower = Character.toLowerCase(l);
            char higher = Character.toLowerCase(r);

            if (!alphanumeric.contains(lower)){
                left++;
                continue;
            }

            if (!alphanumeric.contains(higher)){
                right--;
                continue;
            }

            if (lower != higher){
                return false;
            }
            
            left++;
            right--;
        }

        return true;
    }   
}
