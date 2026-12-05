class Solution {
    public int longestConsecutive(int[] nums) {
        int size = nums.length;
        int result = size == 0 ? 0 : 1;
        Map<Integer, Integer> dp = new HashMap<Integer, Integer>();

        for(int i = 0; i < size; i++ ) {
            dp.put(nums[i], -1);
        }

        for(int i = 0; i < size; i++) {
            int curr = nums[i], cnt = 0;

            if(dp.get(nums[i] - 1) != null) continue;

            while(dp.get(curr) != null) {
                cnt++;
                curr++;
            }

            result = Math.max(result, cnt);
        }

        return result;
    }
}


//go from a dead end only don't go from both side
// O(N)
// O(N)
