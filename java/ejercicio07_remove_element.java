class Solution {
    public int removeElement(int[] nums, int val) {
        int k = nums.length;
        int i = 0;

        while (i < k) {
            if (nums[i] == val) {
                for (int j = i; j < k - 1; j++) {
                    nums[j] = nums[j + 1];
                }
                k--;
            } else {
                i++;
            }
        }

        return k;
    }
}
