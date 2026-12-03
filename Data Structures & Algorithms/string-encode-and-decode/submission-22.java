class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        
        for(String word: strs) {
            sb.append(word.length()).append("/").append(word);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();

        for(int i = 0; i < str.length(); ) {
            int j = i;
            while(str.charAt(j) != '/') {
                j++;
            }

            int len = Integer.parseInt(str.substring(i, j));
            String decodedItem = str.substring(j + 1, j + 1 + len);

            decoded.add(decodedItem);
            i = j + 1 + len;
        }
        return decoded;
    }
}