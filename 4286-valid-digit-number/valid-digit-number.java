class Solution {
    public boolean validDigit(int n, int x) {
        boolean oc=false;
        boolean st=false;
        while(n!=0){
            if(n%10==x) oc=true;
            if(n/10==0 && n%10!=x) st=true;
            n/=10;
        }
        return oc&&st;
    }
}