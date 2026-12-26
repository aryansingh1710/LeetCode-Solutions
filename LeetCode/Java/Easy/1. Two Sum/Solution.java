import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        
        ArrayList<int[]> pair=new ArrayList<>();

        for(int i=0;i<n;i++){
            pair.add(new int[]{nums[i],i});
        }

        pair.sort((a,b)->Integer.compare(a[0],b[0]));

        int left=0;
        int right=pair.size()-1;

        while(left<right){
            int sum=pair.get(left)[0]+pair.get(right)[0];

            if(sum==target){
                return new int[]{pair.get(left)[1],pair.get(right)[1]};
            }
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }
        }

        return new int[]{-1,-1};
    }
}