class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0, r = numbers.length - 1;

        while(l < r) {
            int res = numbers[l] + numbers[r];
            if(res == target) {
                return new int[]{l + 1, r + 1};
            }
            else if(res < target) {
                l++;
            }
            else r--;
        }
        return new int[0];
    }
}

// [2, 3, 4, 5, 7] target = 8

// 2, 3
// 2, 4
// 2, 5
// 3, 4
// 3, 5
// 2, 7
// 4, 5
// 3, 7
// 4, 7
// 5, 7