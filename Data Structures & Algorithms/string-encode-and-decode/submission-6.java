class Solution {

    public String encode(List<String> strs) {

        StringBuilder encodedSb = new StringBuilder("");

        for (String string : strs){
            encodedSb.append(string.length());
            encodedSb.append("#");
            encodedSb.append(string);
        }

        String encodedString = encodedSb.toString();

        return encodedString;
    }

    public List<String> decode(String str) {

        StringBuilder sizeOfString = new StringBuilder("");

        List<String> decodedString = new ArrayList<>();

        StringBuilder wordSb = new StringBuilder("");

        for (int i = 0; i < str.length(); i++){

            

            if (str.charAt(i) == '#'){
                i++;
                String lengthString = sizeOfString.toString();
                int length = Integer.parseInt(lengthString);

                int limit = i + length;
                for (int j = i; j < limit; j++){
                    wordSb.append(str.charAt(j));
                    i++;
    
                }
                i--;
                String word = wordSb.toString();
                decodedString.add(word);
                wordSb.setLength(0);
                sizeOfString.setLength(0);
                
            }
            else{
                sizeOfString.append(str.charAt(i));
            }

            



        }

        return decodedString;
    }
}
