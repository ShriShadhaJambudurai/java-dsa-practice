package slidingWindow;

import java.util.Deque;
import java.util.ArrayDeque;

class SlidingWindowMaximum {
    public static void main(String[] args) {

        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        Deque<Integer> deque = new ArrayDeque<>();

        for (int right = 0; right < arr.length; right++) {

            while (!deque.isEmpty() && deque.peekFirst() <= right - k) {
                deque.removeFirst();
            }

            while (!deque.isEmpty() &&
                   arr[deque.peekLast()] < arr[right]) {
                deque.removeLast();
            }

            deque.addLast(right);

            if (right >= k - 1) {
                System.out.print(arr[deque.peekFirst()] + " ");
            }
        }
    }
}
