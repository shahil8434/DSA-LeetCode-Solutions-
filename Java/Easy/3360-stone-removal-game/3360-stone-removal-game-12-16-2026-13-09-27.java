class Solution {
    public boolean canAliceWin(int n) {
        
        if(n < 10){
            return false;
        }

        int k = 10;

        while(n >= k){
            n = n - k;
            k = k - 1;
        }
        if(k % 2 == 0){
            return false;
        }
        return true;
    }
}