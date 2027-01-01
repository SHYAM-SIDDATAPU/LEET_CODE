class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int f[]=new int[51];
        for(int i:nums) f[i]++;
        int r=0;
        for(int i=0;i<51;i++)
            if(f[i]==2) r^=i;
        return r;
    }
}