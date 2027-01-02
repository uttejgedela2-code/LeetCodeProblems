class Solution {
    public long pickGifts(int[] gifts, int k) {

    PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());

     for(int i=0;i<gifts.length;i++){
          pq.add(gifts[i]);
     }   
    
    int ans=0;
    while(k-->0){
        
       ans=(int)Math.sqrt(pq.poll());
       pq.add(ans);
    }


    long totalgifts=0;
    for(int val: pq){
       totalgifts+=val;
    }

   return totalgifts;
    }
}