class Solution {
    public int minDeques(int[] arr) {
        // code here
        int n = arr.length;
        
        if (n <= 1) {
            return n;
        }
        
        Integer[] indices = new Integer[n];
        
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        
        Arrays.sort(indices, (a, b) -> 
            Integer.compare(arr[a], arr[b])
        );
        
        int peaks = 0;
        
        for (int i = 1; i < n - 1; i++) {
            if (indices[i] > indices[i - 1] &&
                indices[i] > indices[i + 1]) {
                
                peaks++;        
            }
        }
        
        return peaks + 1;
    }
};