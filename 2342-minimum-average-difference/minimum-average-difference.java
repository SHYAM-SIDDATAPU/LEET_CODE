class Solution {
    public int minimumAverageDifference(int[] nums) {
        long minR=Long.MAX_VALUE,pref=0,sum=0;
        int n=nums.length;
        int indR=n;
        for(int i:nums) sum+=i;
        for(int i=0;i<n;i++){
            pref+=(long)nums[i];
            sum-=(long)nums[i];
            long avgDiff;
            if(n-i-1!=0)
               avgDiff=Math.abs(pref/(i+1)-sum/(n-i-1));
            else 
               avgDiff=Math.abs(pref/(i+1));
            if(minR>avgDiff){
                minR=avgDiff;
                indR=i;
            }
        }
        return indR;
    }
}