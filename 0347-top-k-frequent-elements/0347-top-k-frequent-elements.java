class Solution {
    // Using Max-Heap
    // Time Complexity(Worst Case) - O(NlogN)|
    // O(N) --> for Store freq in Map + O(NlogN) --> for Map to Max-Heap(Insert/push) + O(klogN) --> for result array (poll/pop) 
     class Pair{
        int f;
        int s;

        Pair(int first,int second){
         this.f = first;
         this.s = second;
        }
     }
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> dict = new HashMap<>();

        for(int num : nums) {
            dict.put(num, dict.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Pair> pq =
            new PriorityQueue<>((a, b) -> {
                if(a.f != b.f)
                    return Integer.compare(b.f, a.f);

                return Integer.compare(b.s, a.s);
            });

        for(Map.Entry<Integer, Integer> entry : dict.entrySet()) {
            
            Pair newPair = new Pair(entry.getValue(), entry.getKey());
            
                pq.offer(newPair);
            
        }

        int[] result = new int[k];
        int j = 0;

        while(!pq.isEmpty() && j != k) {
            result[j++] = pq.poll().s;
        }

        return result;
    }
}