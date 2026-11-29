class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<Integer>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        for(int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String current = new String(chars);
            if(!map.containsKey(current)) {
                map.put(current, new ArrayList<Integer>());
            }
            map.get(current).add(i);
        }


        for(String key : map.keySet()) {
            List<String> subAnswer = new ArrayList<String>();
            for(Integer value: map.get(key)) {
                subAnswer.add(strs[value]);
            }
            result.add(subAnswer);
        }

        return result;
    }
}
