class Solution {
    public int longestConsecutive(int[] nums) {
        int size = nums.length;
        int result = 0;
        Map<Integer, Integer> dp = new HashMap<Integer, Integer>();

        for(int i = 0; i < size; i++ ) {
            dp.put(nums[i], -1);
        }

        for(int i = 0; i < size; i++) {
            if(dp.getOrDefault(nums[i], 0) != -1) continue;

            int curr = nums[i];
            int prev = curr - 1, next = curr + 1;
            int left = 0, right = 0;
            while(dp.get(prev) != null) {
                left++;
                dp.put(prev, 1);
                prev--;
            }

            while(dp.get(next) != null) {
                right++;
                dp.put(next, 1);
                next++;
            }

            System.out.println(curr + " " + left + " " + right);
            result = Math.max(result, left + right + 1);
        }

        return result;
    }

    // public void union
}



// O(N*N)
// O(N)
