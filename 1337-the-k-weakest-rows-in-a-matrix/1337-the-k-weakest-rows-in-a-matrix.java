class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> {
                if(a[0] != b[0])
                return a[0] - b[0];
                return a[1] - b[1];
            });

            for(int i = 0; i < mat.length; i++){
                int c = 0;
                for(int j = 0; j < mat[0].length; j++){
                    if(mat[i][j] == 1) c++;
                }

                pq.offer(new int[]{c,i});
            }

            int res[] = new int[k];
             int j = 0;
            while(j != k){
            res[j++] = pq.poll()[1];
            }
            return res;
    }
}