class Solution {
    public int secondHighest(String s) {
        int max1=-1,max2=-1;
        for(char i:s.toCharArray())
            if(Character.isDigit(i)){
                int digit=i-'0';
                if(max1<digit){
                    max2=max1;
                    max1=digit;
                }
                else if(max1>digit && max2<digit) max2=digit;
            }
        return max2;
    }
}