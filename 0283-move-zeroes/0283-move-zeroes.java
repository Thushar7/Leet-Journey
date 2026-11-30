class Solution {
    public void moveZeroes(int[] nums) {
        int i=0;
        for(int x=0;x<nums.length;x++)
        {
            if(nums[i]==0 && nums[x]!=0)
            {
                int temp=nums[i];
                nums[i]=nums[x];
                nums[x]=temp;
                i++;
            }
            else if(nums[i]!=0)
            {
                i++;
            }
        }
    }
}