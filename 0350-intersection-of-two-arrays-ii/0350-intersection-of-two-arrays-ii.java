class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < nums1.length; i++) {
            mp.put(nums1[i], mp.getOrDefault(nums1[i], 0) + 1);
        }
        List<Integer> ls = new ArrayList<>();

        for (int i = 0; i < nums2.length; i++) {
            if (mp.getOrDefault(nums2[i],0)>0) {
             ls.add(nums2[i]);
             mp.put(nums2[i],mp.get(nums2[i])-1);   
            }
        }
        return ls.stream().mapToInt(Integer::intValue).toArray();
    }
}