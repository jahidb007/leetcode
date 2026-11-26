class Solution {
    public boolean canAliceWin(int n) {
        int k = 10;
        while(k>0){
            if(n>=k){
                n = n -k;
            } else break;
            k--;
        }
    if(k%2==0){
        return false;
    } else return true;

    }
}