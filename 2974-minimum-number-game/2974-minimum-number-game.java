class Solution {
    public int[] numberGame(int[] nums) {
        
        PriorityQueue<Integer> pq=new PriorityQueue<>();

        for(int i=0;i<nums.length;i++){
            pq.add(nums[i]);
        }
        int[] result=new int[nums.length];


       int i=0;
        while(!pq.isEmpty()){
           int p1=pq.poll();
            int p2=pq.poll();

            result[i++]=p2;
            result[i++]=p1;
            
        }
        return result;
    }
}