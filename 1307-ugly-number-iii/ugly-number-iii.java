class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;
        long ans = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (countOfUgly(mid, a, b, c) >= n) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) ans;
    }

    public long countOfUgly(long mid, int a, int b, int c) {
        long ab = lcm(a, b, mid);
        long ac = lcm(a, c, mid);
        long bc = lcm(b, c, mid);
        long abc = lcm(ab, c, mid);

        return mid / a + mid / b + mid / c
                - mid / ab - mid / ac - mid / bc
                + mid / abc;
    }

    public long lcm(long x, long y, long limit) {
        return (x / gcd(x, y)) * y > limit
                ? limit + 1
                : (x / gcd(x, y)) * y;
    }

    public long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}