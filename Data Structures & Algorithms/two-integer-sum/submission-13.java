class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int current = nums[i];
            int find = target - current;
            if(map.containsKey(find)) {
                return new int[] {map.get(find), i};
            }

            map.putIfAbsent(current, i);
        }

        return new int[2];
    }
}
