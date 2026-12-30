class Solution {
    public long findPermutationDifference(String s, String t) {
        long res = 0;
        int n = s.length();
        HashMap<Character,List<Integer>> mps = new HashMap<>();
        HashMap<Character,List<Integer>> mpt = new HashMap<>();

        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(!mps.containsKey(ch)){
                mps.put(ch,new ArrayList<>());
            }
            mps.get(ch).add(i);
        }

        for(int i=0;i<n;i++){
            char ch = t.charAt(i);
            if(!mpt.containsKey(ch)){
                mpt.put(ch,new ArrayList<>());
            }
            mpt.get(ch).add(i);
        }

        for(Map.Entry<Character,List<Integer>> e : mps.entrySet()){
            char ch = e.getKey();
            List<Integer> l1 = e.getValue();
            List<Integer> l2 = mpt.get(ch);
            Collections.sort(l1);
            Collections.sort(l2);
            int j = 0;
            while(j < l1.size() || j < l2.size()){
                res += Math.abs(l1.get(j) - l2.get(j));
                j++;
            }
        }

        return res;
    }
}