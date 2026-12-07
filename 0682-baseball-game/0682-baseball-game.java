class Solution {
    public int calPoints(String[] operations) {
        
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<operations.length;i++){
            String x=operations[i];
            
            if(x.equals("+")){
                int top1=st.pop();
                int top2=st.peek();
                int ans=top1+top2;
                st.push(top1);
                st.push(ans);
            }
            else if(x.equals("D")){
                    int dou=st.peek();
                    int ans=dou*2;
                    
                    st.push(ans);
            }
            else if(x.equals("C")){
                st.pop();
            }
           else{
            st.push(Integer.valueOf(x));
           }
        }
        int res=0;
        while(!st.isEmpty()){
             res+=st.pop();
        }
        return res;
    }
}