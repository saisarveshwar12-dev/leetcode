import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> events = new ArrayList<>(buildings.length * 2);
        for (int[] b : buildings) {
            events.add(new int[]{b[0], -b[2]}); // building start
            events.add(new int[]{b[1], b[2]});  // building end
        }

        events.sort((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        Map<Integer, Integer> delayed = new HashMap<>();
        maxHeap.offer(0);

        int prevMax = 0;
        List<List<Integer>> result = new ArrayList<>();

        for (int[] event : events) {
            int x = event[0];
            int h = event[1];

            if (h < 0) {
                maxHeap.offer(-h);
            } else {
                delayed.put(h, delayed.getOrDefault(h, 0) + 1);
            }

            while (!maxHeap.isEmpty()) {
                int top = maxHeap.peek();
                int rem = delayed.getOrDefault(top, 0);
                if (rem > 0) {
                    maxHeap.poll();
                    if (rem == 1) {
                        delayed.remove(top);
                    } else {
                        delayed.put(top, rem - 1);
                    }
                } else {
                    break;
                }
            }

            int currMax = maxHeap.peek();
            if (currMax != prevMax) {
                result.add(Arrays.asList(x, currMax));
                prevMax = currMax;
            }
        }

        return result;
    }
}