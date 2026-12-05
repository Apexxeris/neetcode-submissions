class Solution {
    public boolean isPalindrome(String s) {

        Set<Character> alphanumeric = new HashSet<>();
        String lettersAndNumbers = "abcdefghijklmnopqrstuvwxyz0123456789";

        for (int i = 0; i < lettersAndNumbers.length(); i++){
            alphanumeric.add(lettersAndNumbers.charAt(i));
        }
        
        s = s.toLowerCase();
        
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++){
            if (alphanumeric.contains(s.charAt(i))){
                sb.append(s.charAt(i));
            }
        }

        String newS = sb.toString();

        System.out.println(newS);

        int left = 0;
        int right = newS.length() - 1;

        while (left < right){
            if (newS.charAt(left) != newS.charAt(right)){
                return false;
            }
            else {
                left++;
                right--;
            }
        }

        return true;
    }   
}
