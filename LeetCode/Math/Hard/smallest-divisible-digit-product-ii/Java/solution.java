class Solution {
    private static final int[][] GCD = {
        {},
        {1},
        {2, 1},
        {3, 1, 1},
        {4, 1, 2, 1},
        {5, 1, 1, 1, 1},
        {6, 1, 2, 3, 2, 1},
        {7, 1, 1, 1, 1, 1, 1},
        {8, 1, 2, 1, 4, 1, 2, 1},
        {9, 1, 1, 3, 1, 1, 3, 1, 1},
    };

    private static final int MAXN = 200001;
    private final long[] rem = new long[MAXN];
    private final char[] buf = new char[MAXN + 1];

    public String smallestNumber(String num, long t) {
        long temp = t >> Long.numberOfTrailingZeros(t);
        for (int i : new int[]{3, 5, 7}) {
            while (temp % i == 0) {
                temp /= i;
            }
        }

        if (temp > 1) {
            return "-1";
        }

        int n = num.length();
        rem[0] = t;
        rem[n] = 0;
        int pos = n - 1;

        for (int i = 0; i < n; i++) {
            if (num.charAt(i) == '0') {
                pos = i;
                break;
            }
            long digit = num.charAt(i) - '0';
            rem[i + 1] = rem[i] / GCD[(int) digit][(int) (rem[i] % digit)];
        }

        if (rem[n] == 1) {
            return num;
        }

        char[] chars = num.toCharArray();

        for (int i = pos; i >= 0; i--) {
            while (++chars[i] <= '9') {
                long digit = chars[i] - '0';
                long curr = rem[i] / GCD[(int) digit][(int) (rem[i] % digit)];
                int k = 9;
                for (int j = n - 1; j > i; j--) {
                    while (curr % k != 0) {
                        k--;
                    }
                    curr /= k;
                    chars[j] = (char) ('0' + k);
                }
                if (curr == 1) {
                    return new String(chars);
                }
            }
        }

        int p = MAXN + 1;
        for (int i = 9; i > 1; i--) {
            while (t % i == 0) {
                buf[--p] = (char) (i + '0');
                t /= i;
            }
        }

        while (MAXN - p < n) {
            buf[--p] = '1';
        }

        return new String(buf, p, MAXN + 1 - p);
    }
}
