class Solution {
    public void printPyramid(int n) {
        // code here
        for(int i = 1; i <= n; i++){
            
            //Print Spaces
            for(int j = 1; j <= n - i; j++){
                System.out.print(" ");
            }
            
            //Print Stars
            for(int j = 1; j <= 2*i-1; j++){
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
}