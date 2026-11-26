class Solution {
    public static int gcd(int a, int b) {
        // code here 
        while ( b != 0){ //using euclidean algorithm GCD(b, a % b) till b becomes 0 
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
