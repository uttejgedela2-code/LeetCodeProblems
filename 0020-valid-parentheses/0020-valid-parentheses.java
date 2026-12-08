class Solution {
    public boolean isValid(String s) {
        
        Stack<Character> st=new Stack<>();
        boolean valid=true;

        for(int i=0;i< s.length();i++){
            char ch=s.charAt(i);

            if(ch=='(' || ch=='[' || ch=='{'){
                    st.push(ch);
            }
            else
            {
                if(st.isEmpty()){
                    valid = false;
                    break;
                }

                char top=st.pop();

                if(ch==')' && top!='('   ||   ch==']' && top!='['  ||      ch=='}' && top!= '{'){
                    valid=false;
                }
            }
            
        }
        
           
              
                if(!st.isEmpty()){
                    valid=false;
                    
                }
        return valid;
    }
}