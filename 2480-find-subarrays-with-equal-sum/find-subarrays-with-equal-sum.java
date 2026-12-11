class Solution {
    public boolean findSubarrays(int[] nums) {
        HashSet<Integer> h=new HashSet<>();
        for(int i=0;i<nums.length-1;i++){
            int sum=nums[i]+nums[i+1];
            if(h.contains(sum)) return true;
            h.add(sum);
        }
        return false;
    }
}