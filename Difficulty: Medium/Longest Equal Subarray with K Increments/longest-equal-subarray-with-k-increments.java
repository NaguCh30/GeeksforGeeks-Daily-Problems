import java.util.*;

class Solution {
    public int longestEqualK(int[] arr, int k) {

        int left = 0;
        int maxLength = 0;
        long sum = 0;

        Deque<Integer> deque = new ArrayDeque<>();

        for (int right = 0; right < arr.length; right++) {

            sum += arr[right];

            // Maintain decreasing order in deque
            while (!deque.isEmpty() &&
                   arr[deque.peekLast()] < arr[right]) {
                deque.pollLast();
            }

            deque.offerLast(right);

            // Shrink window if increments exceed k
            while ((long) arr[deque.peekFirst()] *
                   (right - left + 1) - sum > k) {

                sum -= arr[left];

                if (deque.peekFirst() == left) {
                    deque.pollFirst();
                }

                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}