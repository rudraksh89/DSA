class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for(int i=0;i<n;i++){
            total += nums[i];
        }
        long pre = 0;
        long min = Integer.MAX_VALUE;
        int idx = -1;
        for(int i=0;i<n;i++){
            pre += nums[i];
            long l = pre / (i+1);
            long r = (i == n-1) ? 0 : (total - pre) / (n-i-1);
            if(min > Math.abs(l - r)){
                idx = i;
                min = Math.abs(l - r);
            }
        }
        return idx;
    }
}