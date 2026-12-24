import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        if (valueDiff < 0 || indexDiff <= 0) {
            return false;
        }

        long width = (long) valueDiff + 1;
        Map<Long, Long> buckets = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            long num = nums[i];
            long bucketId = Math.floorDiv(num, width);

            if (buckets.containsKey(bucketId)) {
                return true;
            }
            if (buckets.containsKey(bucketId - 1) && num - buckets.get(bucketId - 1) <= valueDiff) {
                return true;
            }
            if (buckets.containsKey(bucketId + 1) && buckets.get(bucketId + 1) - num <= valueDiff) {
                return true;
            }

            buckets.put(bucketId, num);

            if (i >= indexDiff) {
                long expiredId = Math.floorDiv((long) nums[i - indexDiff], width);
                buckets.remove(expiredId);
            }
        }

        return false;
    }
}