class Solution {
    public int subarraySum(int[] nums, int k) {
        // map: prefix sum -> how many times was it met
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // empty prefix meets only one time

        int prefixSum = 0;
        int result = 0;

        for (int num : nums) {
            prefixSum += num;

            // look for, how many times the sum = prefixSum - k
            int need = prefixSum - k;
            if (prefixCount.containsKey(need)) {
                result += prefixCount.get(need);
            }

            // save the current prefix sum
            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }

        return result;
    }
}