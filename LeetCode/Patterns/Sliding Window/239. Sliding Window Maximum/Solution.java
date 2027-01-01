class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int right = 0; right < k; right++){
           while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[right]) {
            dq.removeLast();
            }
            dq.addLast(right);
        }
        ans.add(nums[dq.peekFirst()]);
        for(int right=k;right<nums.length;right++){
            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[right]){
                dq.removeLast();
            }
            dq.addLast(right);
            if(!dq.isEmpty() && dq.peekFirst() <= right-k){
              dq.removeFirst();
            }
            ans.add(nums[dq.peekFirst()]);
        }
        return ans.stream()
          .mapToInt(Integer::intValue)
          .toArray();
    }
}