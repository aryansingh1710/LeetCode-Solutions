class Solution {
    public int totalFruit(int[] f) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=f.length;
        int left=0;
        int maxlen=0;

        for(int right=0;right<n;right++){
           while(map.size()>2){
            map.remove(f[left++]);
           } 

           map.put(f[right], map.getOrDefault(1, 0) + 1);

           maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}