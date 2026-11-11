class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> mp=new HashMap<>();
        int[] a=new int[2];
        for(int i=0;i<nums.length;i++)
        {
            int comp=target-nums[i];
            if(mp.containsKey(comp))
            {
                a[0]=mp.get(comp);
                a[1]=i;
            }
            else{
                mp.put(nums[i],i);
            }
        }
        return a;
    }
}