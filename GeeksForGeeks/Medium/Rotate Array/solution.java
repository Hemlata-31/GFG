class Solution {
    public void rotateArr(int arr[], int d) {
        // code here
        int n = arr.length;
        d = d % n;
        reverse(arr,0,d-1);
        reverse(arr,d,n-1);
        reverse(arr,0,n-1);
    }

 static void reverse(int arr[], int first, int last){
     while(first < last){
         int temp = arr[first];
         arr[first] = arr[last];
         arr[last] = temp;
         first++;
         last--;
     }
  }
}