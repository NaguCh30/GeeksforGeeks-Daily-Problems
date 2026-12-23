class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        // code here
        
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(arr[0]);
        
        for (int i = 1; i < arr.length; i++) {
            
            if (arr[i] >= ans.get(0)) {
                ans.add(0, arr[i]);
            } else {
                ans.add(arr[i]);
            }
        }
        
        return ans;
    }
}