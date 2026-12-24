import java.util.*;

class RecentCounter {
    private final Deque<Integer> queue;

    public RecentCounter() {
        queue = new ArrayDeque<>();
    }

    public int ping(int t) {
        queue.offerLast(t);
        int windowStart = t - 3000;
        while (!queue.isEmpty() && queue.peekFirst() < windowStart) {
            queue.pollFirst();
        }
        return queue.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */