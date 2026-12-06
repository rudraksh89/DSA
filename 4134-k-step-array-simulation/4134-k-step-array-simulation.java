class Solution {
    public int[] simulateArray(int[] nums, int k) {
        while(k-- > 0){
            int[] arr = nums.clone();
            for(int i=0;i<arr.length;i++){
                int change = 0;
                int l = (i == 0) ? 0 : (nums[i] > nums[i-1]) ? 1 : 0;
                int r = (i == arr.length-1) ? 0 : (nums[i] <= nums[i+1]) ? -1 : 0;
                change = l+r;
                arr[i] += change;
            }
            nums = arr;
        }
        return nums;
    }
}