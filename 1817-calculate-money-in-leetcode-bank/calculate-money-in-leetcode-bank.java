class Solution {
    public int totalMoney(int n) {
        int weeks=n/7;
        int i=0,money=0;
        while(weeks!=0){
            for(int j=1;j<=7;j++){
                money+=j;
                money+=i;
            }
            weeks--;
            i++;
        }
        int days=n%7;
        for(int j=1;j<=days;j++) money+=i+j;
        return money;
    }
}