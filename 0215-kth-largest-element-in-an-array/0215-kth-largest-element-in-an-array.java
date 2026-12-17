class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq=new  PriorityQueue<Integer>(Collections.reverseOrder());
        for(int x:nums) pq.add(x);
        while(k!=0){
            if(k==1) return pq.peek();
            pq.poll();
            k--;
        }
        return pq.peek();
    }
}