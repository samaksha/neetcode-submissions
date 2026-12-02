class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        
        for(String word: strs) {
            sb.append(word.length()).append("/").append(word);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        char[] strs = str.toCharArray();
        List<String> decoded = new ArrayList<>();

        for(int i = 0; i < str.length();) {
            int len = 0;
            while(strs[i] != '/') {
                len = len*10 + (strs[i] - '0');
                i++;
            }

            String decodedString = new String(strs, i + 1, len); 
            decoded.add(decodedString);

            i = i + len + 1;
        }

        return decoded;
    }
}

//N, M
// O(N)*O(M)