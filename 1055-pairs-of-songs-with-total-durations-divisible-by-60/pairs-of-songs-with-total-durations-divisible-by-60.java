class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans = 0;

        for (int i = 0; i < time.length; i++) {
            int req = time[i] % 60;
            int have = (60 - req) % 60;

            if (map.containsKey(have)) {
                ans += map.get(have);
            }

            map.put(req, map.getOrDefault(req, 0) + 1);
        }
        return ans;
    }
}