class Solution {
    public int lengthOfLongestSubstring(String s) {
        
      HashMap<Character,Integer> hm=new HashMap<>();

    int l=0;
    int ans=0;
      for(int r=0;r<s.length();r++)
      {
            char ch=s.charAt(r);
            hm.put(ch,hm.getOrDefault(ch,0)+1);

            while(hm.get(ch)>1)
            {

                    int rs=hm.get(s.charAt(l));
                    hm.put(s.charAt(l),rs-1);
                    if(hm.get(s.charAt(l))==0)
                    {
                        hm.remove(s.charAt(l));
                    }

                    l++;
            }

            ans=Math.max(ans,r-l+1);
      }

return ans;
        
    }
}