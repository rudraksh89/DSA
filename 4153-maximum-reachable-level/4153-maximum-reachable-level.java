class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int res = x;
        if(x < 70){
            while(res < 70 && fastRate <= t){
                res++;
                t -= fastRate;
            }
        }

        if(res >= 70 && t != 0){
            while(res < 100 && slowRate <= t){
                res ++;
                t -= slowRate;
            }
        }

        return res;
    }
}

