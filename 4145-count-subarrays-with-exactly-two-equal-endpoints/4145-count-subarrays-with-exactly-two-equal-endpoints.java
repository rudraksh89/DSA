class Solution {
    public int countSubarrays(int[] nums) {
        int n = nums.length;
        int ans = 0;
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            int freq = mp.getOrDefault(nums[i],0);
            if(freq > 0) ans++;
            mp.put(nums[i],freq+1);
        }
        return ans;
    }
}