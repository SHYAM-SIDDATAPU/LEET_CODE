class Solution {
    public boolean isTrionic(int[] nums) {
        boolean a=false;
        boolean b=false;
        boolean c=false;
        int j=0,k=0;
        for(int i=1;i<nums.length;i++)
            if(nums[i-1]<nums[i]) a= true;
            else {
                j=i-1;
                break;
            }
        for(j=j;j<nums.length-1;j++)
            if(nums[j]>nums[j+1]) b= true;
            else {
                k=j;
                break;
            }
        for(k=k;k<nums.length-1;k++)
            if(nums[k]<nums[k+1]) c= true;
            else
                return false;
          return a&&b&&c;
    }
}