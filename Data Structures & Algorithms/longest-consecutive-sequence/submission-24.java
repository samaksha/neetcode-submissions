class Solution {
    public int longestConsecutive(int[] nums) {
        int size = nums.length;
        int res = 0;

        HashSet<Integer> set = new HashSet<>();

        for(int num: nums) {
            set.add(num);
        }

        for(int num: nums) {
            if(!set.contains(num - 1)) {
                int length = 0;
                while(set.contains(num++)) {
                    length++;
                }
                res = Math.max(res, length);
            }
        }

        return res;
    }
}


//go from a dead end only don't go from both side
// O(N)
// O(N)
