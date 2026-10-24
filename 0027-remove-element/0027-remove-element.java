class Solution {
    public int removeElement(int[] nums, int val) {
        List<Integer> n=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            n.add(nums[i]);
        }
        n=n.stream().filter(x->x!=val).collect(Collectors.toList());
        for(int i=0;i<n.size();i++){
            nums[i]=n.get(i);
        }
        return n.size();
    }
}