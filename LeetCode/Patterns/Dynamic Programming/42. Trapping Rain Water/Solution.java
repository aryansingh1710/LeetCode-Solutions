import java.util.*;
class Solution {
    public int trap(int[] height) {
       int n=height.length;
       int left=0;
       int right=n-1;

       int leftmost=0;
       int rightmost=0;
       int water=0;

       while(left<right){
          if(height[left]<height[right]){
            leftmost=Math.max(height[left],leftmost);
            water+=leftmost-height[left];
            left++;
          }
          else{
            rightmost=Math.max(height[right],rightmost);
            water+=rightmost-height[right];
            right--;
          }
       }
       return water;
    }
}
