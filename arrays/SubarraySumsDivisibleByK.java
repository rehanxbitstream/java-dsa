public class SubarraySumsDivisibleByK{
   public int subarraysDivByK(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            sum += nums[i];

            int rem = sum % k;

            // Handle negative remainder
            if (rem < 0) {
                rem += k;
            }

            // Count previous occurrences
            count += map.getOrDefault(rem, 0);

            // Update remainder frequency
            map.put(rem, map.getOrDefault(rem, 0) + 1);
        }

        return count;
    }
}
