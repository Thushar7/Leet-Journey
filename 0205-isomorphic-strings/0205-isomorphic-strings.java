class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character,Character> mp=new LinkedHashMap<>();
        Map<Character,Character> mpp=new LinkedHashMap<>();
        for(int i=0;i<s.length();i++){
           char a=s.charAt(i);
           char b=t.charAt(i);

           if(mp.containsKey(a) && mp.get(a)!=b)
           {
            return false;
           }
           if(mpp.containsKey(b) && mpp.get(b)!=a)
           {
            return false;
           }

           mp.put(a,b);
           mpp.put(b,a);
        }
        return true;
    }
}