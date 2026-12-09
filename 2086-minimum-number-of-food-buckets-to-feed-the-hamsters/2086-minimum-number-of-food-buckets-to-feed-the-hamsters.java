class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        HashSet<Integer> set = new HashSet<>();
    
        for(int i=0;i<n;i++){
            
            if(hamsters.charAt(i) == 'H'){
                if(set.contains(i-1) || set.contains(i+1)) continue;
                else if(i+1 < n && hamsters.charAt(i+1) == '.'){
                    set.add(i+1);
                    ans++;
                }
                else if(i-1 >= 0 && hamsters.charAt(i-1) == '.') {
                    set.add(i-1);
                    ans++;
                }
                else return -1;
            }else continue;
        }
        return ans;
    }
}