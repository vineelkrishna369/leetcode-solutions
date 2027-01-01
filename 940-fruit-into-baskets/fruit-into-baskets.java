
class Solution {
    public int totalFruit(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int max = 0;
        int n = nums.length;

        for (int r = 0; r < n; r++) {

            // Increase frequency
            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            // Shrink window if distinct fruits > 2
            while (map.size() > 2) {

                int fruit = nums[left];

                // Decrease frequency
                map.put(fruit, map.get(fruit) - 1);

                // Remove key if frequency becomes 0
                if (map.get(fruit) == 0) {
                    map.remove(fruit);
                }

                left++;
            }

            // Update maximum window length
            max = Math.max(max, r - left + 1);
        }

        return max;
    }
}
   