class Solution {
    public int removeDuplicates(int[] nums) {
        Map<Integer,Integer> org = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int count=1;
            if(org.get(nums[i])==null){
                org.put(nums[i],1);
            }
            else{
                org.put(nums[i],org.get(nums[i])+1);
            }
        }
        TreeSet<Integer> fin = new TreeSet<>(org.keySet());
        int count=0;
        for(Integer i:fin){
            nums[count]=i;
            count++;
        }
        return org.keySet().size();
    }
}