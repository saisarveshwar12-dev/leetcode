class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int evenIdx = 0;
        int oddIdx = 1;
        int n = nums.length;

        while (evenIdx < n && oddIdx < n) {
            while (evenIdx < n && (nums[evenIdx] & 1) == 0) {
                evenIdx += 2;
            }
            while (oddIdx < n && (nums[oddIdx] & 1) == 1) {
                oddIdx += 2;
            }

            if (evenIdx < n && oddIdx < n) {
                int temp = nums[evenIdx];
                nums[evenIdx] = nums[oddIdx];
                nums[oddIdx] = temp;
            }
        }

        return nums;
    }
}