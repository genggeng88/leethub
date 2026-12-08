class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int i = 0, n = nums.length, prefixSum = 0, cnt = 0;
        Map<Integer, Integer> map = new HashMap<>();
        while (i < n) {
            prefixSum += nums[i];
            cnt += map.getOrDefault(prefixSum - goal, 0);
            if (prefixSum == goal) {
                cnt++;
            }
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
            i++;
        }
        return cnt;
    }
}