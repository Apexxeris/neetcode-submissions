class Solution {
    public boolean isPalindrome(String s) {

        Set<Character> alphanumeric = new HashSet<>();
        String lettersAndNumbers = "abcdefghijklmnopqrstuvwxyz0123456789";

        for (int i = 0; i < lettersAndNumbers.length(); i++){
            alphanumeric.add(lettersAndNumbers.charAt(i));
        }
        
        s = s.toLowerCase();

        int left = 0;
        int right = s.length() - 1;

        while (left < right){
            if (!alphanumeric.contains(s.charAt(left))){
                left++;
                continue;
            }

            if (!alphanumeric.contains(s.charAt(right))){
                right--;
                continue;
            }

            if (s.charAt(left) != s.charAt(right)){
                return false;
            }
            
            left++;
            right--;
        }

        return true;
    }   
}
