class Solution {
    public int[] sortByReflection(int[] nums) {
        int s[]= new int[nums.length];
        int n=nums.length;
        for(int i=0;i<n;i++){
            String rev = new StringBuilder(Integer.toBinaryString(nums[i])).reverse().toString();
            s[i] = Integer.parseInt(rev, 2);
        }
        Integer[] idx=new Integer[n];
        for (int i=0;i<n;i++) {
            idx[i]=i;
        }
        Arrays.sort(idx,(a,b) -> {
            if (s[a] != s[b])
                return Integer.compare(s[a], s[b]);
            return Integer.compare(nums[a], nums[b]);
        });
        int result[]=new int[n];
        for (int i=0;i<n;i++) {
            result[i]=nums[idx[i]];
        }
        return result;
    }
}