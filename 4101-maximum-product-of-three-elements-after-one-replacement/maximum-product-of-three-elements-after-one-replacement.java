class Solution {
    public long maxProduct(int[] nums) {
        long max1=0,max2=0,max3=0;
        for(int i:nums){
            long a=Math.abs(i);
            if(a>max3){
                max1=max2;
                max2=max3;
                max3=a;
            }
            else if(a>max2){
                max1=max2;
                max2=a;
            }
            else if(a>max1)
                max1=a;
        }
        return max2*max3*100000;
    }
}