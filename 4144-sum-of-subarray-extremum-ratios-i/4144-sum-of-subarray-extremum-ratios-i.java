class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;
        for(int i=0;i<n;i++){
            int mx = Integer.MIN_VALUE;
            int mn = Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                mx = Math.max(mx,nums[j]);
                mn = Math.min(mn,nums[j]);
                double div = (double)mx/mn;
                ans += div;
            }
        }
        return ans;
    }
}