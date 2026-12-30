class Solution {
    public int totalFruit(int[] f) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=f.length;
        int left=0;
        int maxlen=0;

        for(int right=0;right<n;right++){
           map.put(f[right], map.getOrDefault(f[right], 0) + 1);
           while(map.size()>2){
             map.put(f[left],map.get(f[left])-1);
             if(map.get(f[left])==0){
                map.remove(f[left]);
             }
             left++;
            
           } 

          

           maxlen=Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}