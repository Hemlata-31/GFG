class Solution {
    public boolean armstrongNumber(int n) {
        // code here
        int originalNo = n;
        int sum = 0;
        int count = String.valueOf(n).length();
        
        // armstrong sum
        while(n != 0){
        int digit = n % 10;
        sum += Math.pow(digit, count);
        n /= 10;
        }
        
        if(originalNo == sum){
        return true;
        }
        else{
        return false;
        }
    }
}