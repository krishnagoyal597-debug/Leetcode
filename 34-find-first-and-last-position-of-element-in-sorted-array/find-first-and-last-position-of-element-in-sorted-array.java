class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = findBound(nums, target, true);
        if (first == nums.length || nums[first] != target) {
            return new int[] {-1, -1};
        }

        int afterLast = findBound(nums, target, false);
        return new int[] {first, afterLast - 1};
    }

    // If findFirst is true, finds the first index with nums[i] >= target.
    // Otherwise, finds the first index with nums[i] > target.
    private int findBound(int[] nums, int target, boolean findFirst) {
        int left = 0;
        int right = nums.length; // exclusive

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > target || (findFirst && nums[mid] == target)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}