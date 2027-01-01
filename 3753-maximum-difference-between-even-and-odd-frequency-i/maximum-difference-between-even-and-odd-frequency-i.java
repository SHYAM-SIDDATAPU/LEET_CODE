class Solution {
    public int maxDifference(String s) {
        int f[]=new int[26];
        for(char i:s.toCharArray()) f[i-'a']++;
        int odd=0,even=Integer.MAX_VALUE;
       for(int i=25;i>=0;i--)
        if(f[i]!=0)
            if(f[i]%2==0) even=Math.min(even,f[i]);
            else odd=Math.max(odd,f[i]);
        return odd-even;
    }
}