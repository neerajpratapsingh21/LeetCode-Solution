class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq =
         new PriorityQueue<>((a,b) -> b - a);

         for(int i = 0; i < stones.length; i++){
          pq.add(stones[i]);
         }

         while(!pq.isEmpty()){
            int x = pq.poll();
            if(pq.isEmpty()) return x;
            int y = pq.poll();

            if(x == y) continue;

            pq.add(Math.abs(x-y));
         }
         return 0;
    }
}
