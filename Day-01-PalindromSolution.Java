class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int n = x;
        int reverse =0 ;
        while(n>0){
            int digi = n%10;
            reverse = reverse*10 + digi;
            n = n/10;
        }
        if(reverse == x){
            return true;
        }else{
        return false;
        }
    }
}
