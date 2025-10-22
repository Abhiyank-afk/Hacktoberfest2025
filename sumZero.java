class Solution {
    public int[] sumZero(int n) {
        int[] ans = new int[n];
        int idx = 0;
        // add pairs -i and +i
        for (int i = 1; i <= n / 2; i++) {
            ans[idx++] = -i;
            ans[idx++] = i;
        }
        // if n is odd, put a 0 in the remaining slot
        if (n % 2 == 1) {
            ans[idx] = 0;
        }
        return ans;
    }
}
