class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int distinct=map.size();
        int ans=0;
        if(distinct==k){
            return 0;
        }
        else{
            while(distinct>k){
                char leastChar = '\0';
                int minCount = Integer.MAX_VALUE;
                for (Map.Entry<Character, Integer> entry : map.entrySet()) {
                    if (entry.getValue() < minCount) {
                        minCount = entry.getValue();
                        leastChar = entry.getKey();
                    }
                }
                ans+=minCount;
                map.remove(leastChar);
                distinct--;
            }
        }
        return ans;
    }
}