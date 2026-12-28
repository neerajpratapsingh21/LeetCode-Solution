class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int d[] = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int hi = Math.min(n - 1, i + lights[i]);

                d[l]++;
                d[hi + 1]--;
            }
        }

        int cnt = 0, len = 0, ans = 0;
        for (int i = 0; i < n; i++) {
            cnt += d[i];
            if (cnt == 0)
                len++;
            else {
                ans += (len + 2) / 3;
                len = 0;
            }
        }
        ans += (len + 2) / 3;
        return ans;
    }
}