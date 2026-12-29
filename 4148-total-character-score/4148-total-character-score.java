class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> mp = new HashMap<>();
        int n = chars.length();
        for(int i=0;i<n;i++){
            char ch = chars.charAt(i);
            mp.put(ch,limits[i]);
        }

        int res = 0;
        for(int i=0;i<word.length();i++){
            char ch = word.charAt(i);
            if(mp.containsKey(ch)){
                res++;
                mp.put(ch,mp.get(ch)-1);
                if(mp.get(ch) == 0) mp.remove(ch);
            }else continue;
        }

        return res;
    }
}