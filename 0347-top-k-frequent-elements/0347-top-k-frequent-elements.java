class Solution {
    // Using Max-Heap
    // Time Complexity(Worst Case) - O(NlogN)|
    // O(N) --> for Store freq in Map + O(NlogN) --> for Map to Max-Heap(Insert/push) + O(klogN) --> for result array (poll/pop) 

    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> dict = new HashMap<>();

        for(int num : nums) {
            dict.put(num, dict.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> {
                if(a[0] != b[0])
                    return Integer.compare(b[0], a[0]);

                return Integer.compare(b[1], a[1]);
            });

        for(Map.Entry<Integer, Integer> entry : dict.entrySet()) {

            int[] newPair = {
                entry.getValue(),
                entry.getKey()
            };
                pq.offer(newPair);
            
        }

        int[] result = new int[k];
        int j = 0;

        while(!pq.isEmpty() && j != k) {
            result[j++] = pq.poll()[1];
        }

        return result;
    }
}