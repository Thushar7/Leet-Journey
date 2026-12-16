class Solution {
    public int firstUniqChar(String s) {
        Map<Character,Integer> mp=new LinkedHashMap<>();
        for(int i=0;i<s.length();i++)
        {
            mp.put(s.charAt(i), mp.getOrDefault(s.charAt(i),0)+1);
        }
        for(char c: mp.keySet())
        {
            if(mp.get(c)==1)
            {
                return s.indexOf(c);
            }
        }
        return -1;
    }
}