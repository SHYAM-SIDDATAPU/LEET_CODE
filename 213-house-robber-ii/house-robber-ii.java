class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int exceptFirst=fun(1,nums.length,nums);
        int exceptLast=fun(0,nums.length-1,nums);
        return Math.max(exceptFirst,exceptLast);
    }
    int fun(int j,int n,int[] a){
        int prev1=0,prev2=0;
        for(int i=j;i<n;i++){
            int take =a[i]+prev2;
            int noTake=prev1;
            prev2=prev1;
            prev1=Math.max(take,noTake);
        }
        return prev1;
    }
}