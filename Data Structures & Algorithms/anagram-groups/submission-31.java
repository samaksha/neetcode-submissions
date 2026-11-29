class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        for(int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String current = new String(chars);
            map.putIfAbsent(current, new ArrayList<String>());
            map.get(current).add(strs[i]);
        }



        return new ArrayList<>(map.values());
    }
}

//o(NLoGN)