class Solution {
    public boolean isFascinating(int n) {
        String s=""+n+(2*n)+(3*n);
        int a[]= new int[9];
        for(char i:s.toCharArray()){
            if(i=='0') return false;
            a[i-'0'-1]++;
        }
        for(int i=0;i<9;i++)
            if(a[i]>1 || a[i]==0) return false;
        return true;
    }
}