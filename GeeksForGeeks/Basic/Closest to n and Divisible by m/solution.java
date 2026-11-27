class Solution {
    static int closestNumber(int n, int m) {
        // code here
        int quotient = n / m;
         int num1 = quotient*m;
         int num2 = (quotient + (n*m > 0 ? 1 : -1)) * m;
         
         if(Math.abs(n - num1) < Math.abs(n - num2)){
             return num1;
         }
         else{
             return num2;
         }
    }
}