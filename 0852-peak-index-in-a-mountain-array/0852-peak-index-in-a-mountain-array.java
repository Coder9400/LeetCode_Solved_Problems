class Solution {
    public static int binarySearch(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        int mid;
        int element = 0;

        while (start <= end) {
            mid = (start + end) / 2;
            if (arr[mid] > arr[mid + 1])
                end = mid - 1;
            else
                start = mid + 1;
            if (arr[mid] > arr[element]) {
                element = mid;
            }
        }
        return element;
    }

    public int peakIndexInMountainArray(int[] arr) {
        return binarySearch(arr);
    }
}