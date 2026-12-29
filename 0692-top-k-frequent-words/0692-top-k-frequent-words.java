class Solution {
    class Pair{
        int f;
        String s;

        Pair(int first,String second){
         this.f = first;
         this.s = second;
        }
     }
    public List<String> topKFrequent(String[] words, int k) {
         Map<String, Integer> dict = new HashMap<>();

        for(String num : words) {
            dict.put(num, dict.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Pair> pq =
            new PriorityQueue<>((a, b) -> {
                if(a.f != b.f)
                    return Integer.compare(a.f, b.f);

                return b.s.compareTo(a.s);
            });

        for(Map.Entry<String, Integer> entry : dict.entrySet()) {
            
            Pair newPair = new Pair(entry.getValue(), entry.getKey());
                if(pq.size() < k){
                pq.offer(newPair);
                }else{
                 pq.offer(newPair);
                 pq.poll();
                }
               
            
        }

        List<String> res = new ArrayList<>();

        while(!pq.isEmpty()) {
            res.addFirst(pq.poll().s);
        }

        return res;
    }
    }
