class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        ArrayList<Integer> list = new ArrayList<>();
        int min = arr[0];
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            min = Math.min(min, arr[i]);
            max = Math.max(max, arr[i]); 
        }
        list.add(min);
        list.add(max); 
        
        return list;
    }
}
