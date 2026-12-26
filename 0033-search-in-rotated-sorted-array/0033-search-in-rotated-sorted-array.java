class Solution {
    public static int findAns(int[] arr, int target) {
        int pivot = findPivot(arr);
        if (pivot == -1)
            return binarySearch(arr, 0, arr.length - 1, target);
        if (arr[pivot] == target)
            return pivot;
        if (target >= arr[0])
            return binarySearch(arr, 0, pivot - 1, target);
        return binarySearch(arr, pivot + 1, arr.length - 1, target);
    }

    public static int binarySearch(int[] arr, int start, int end, int target) {
        int s = start;
        int e = end;
        int mid;
        while (s <= e) {
            mid = (s + e) / 2;
            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                s = mid + 1;
            else
                e = mid - 1;
        }
        return -1;
    }

    public static int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        int mid;
        while (start <= end) {
            mid = (start + end) / 2;
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }
            if (arr[mid] <= arr[start]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    public int search(int[] nums, int target) {
        return findAns(nums, target);
    }
}