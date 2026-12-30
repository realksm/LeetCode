class Solution {
    public int smallestNumber(int n, int t) {
        int i = n;
        for(;i < 101;i++) {
            int prod = prod(i);
            if(prod % t == 0) break;
        }
        return i;
    }

    int prod(int n) {
        if(n == 0) return 0;
        int prod = 1;
        while(n != 0) {
            prod *= (n % 10);
            n /= 10;
        }
        return prod;
    }
}
