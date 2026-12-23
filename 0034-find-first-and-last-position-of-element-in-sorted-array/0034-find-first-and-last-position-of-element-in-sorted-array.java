class Solution {
    public int[] ans(int[] nums, int target) {
        int[] ans = { -1, -1 };
        int start = binarySearch(nums, target, true);
        int end = binarySearch(nums, target, false);
        ans[0] = start;
        ans[1] = end;
        return ans;
    }

    public int binarySearch(int[] nums, int target, boolean flag) {
        int start = 0;
        int end = nums.length - 1;
        int mid;
        int ans = -1;
        while (start <= end) {
            mid = (start + end) / 2;
            if (nums[mid] == target) {
                ans = mid;
                if (flag == true) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else if (nums[mid] < target) {
                start = mid + 1;
            } else
                end = mid - 1;
        }
        return ans;
    }

    public int[] searchRange(int[] nums, int target) {
        return ans(nums, target);
    }
}