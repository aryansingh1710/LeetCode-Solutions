class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m=s1.length();
        int n=s2.length();
        HashMap <Character,Integer> map1=new HashMap<>();
        HashMap <Character,Integer> map2=new HashMap<>();
        boolean isTrue=false;
        if (m>n) return false;
        
        for(int i=0;i<m;i++){
            char ch=s1.charAt(i);
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        
        for(int i=0;i<m;i++){
            char ch=s2.charAt(i);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        
        if(map1.equals(map2)){
            return true;
        }

        for(int right=m;right<n;right++){
            char incoming=s2.charAt(right);
            map2.put(incoming, map2.getOrDefault(incoming, 0) + 1);

            char outgoing=s2.charAt(right-m);
            map2.put(outgoing,map2.get(outgoing)-1);

            if (map2.get(outgoing) == 0) {
                map2.remove(outgoing);
            }

            if(map1.equals(map2)){
                return true;
            }
        }
        return false;
    }
}