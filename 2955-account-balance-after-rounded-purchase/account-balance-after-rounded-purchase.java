class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        int rem=purchaseAmount%10;
        if(rem>=0 && rem<=4) rem=0;
        else rem=10;
        return 100-(purchaseAmount/10)*10-rem;
    }
}