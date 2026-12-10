class Solution {
    public int findPeakElement(int[] nums) {
       ArrayList<Integer> list = new ArrayList<>();
       for(int i=0;i<nums.length;i++){
        list.add(nums[i]);
       }
        Arrays.sort(nums);
       int n = nums[nums.length-1];
       return list.indexOf(n);
    }
}