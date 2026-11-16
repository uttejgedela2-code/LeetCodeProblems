class Solution {
    public static boolean ispos(int[] bloomDay,int m,int k,int day){
        int took=0;
        
       for(int i=0;i<bloomDay.length;i++){
         if(bloomDay[i]<= day){
            took++;
         }else{
            took=0;
         }
       
       if(took==k){
        m--;
        took=0;
       }
       if(m==0){
        return true;
       }
       }   
       return false;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        
        int l=1;
        int r=1000000000;
        while(l<=r){
          int mid=l+(r-l)/2;

          if(ispos(bloomDay,m,k,mid)){
            r=mid-1;
          }else{
            l=mid+1;
          }
        }

        int exceed=(int)Math.pow(10,9);
        if(l==exceed+1){
            return -1;
        }
        return l;
    }
}