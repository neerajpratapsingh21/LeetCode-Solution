class Solution {
    public String reorganizeString(String S) {
           Map<Character, Integer> map = new HashMap<>();
        for (char c : S.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (char c : map.keySet()) {
            pq.add(new int[] {map.get(c), c});
        }
        int letter = 0;
        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            int[] first = pq.poll();
            if (letter == 0 || first[1] != sb.charAt(letter - 1)) {
                sb.append((char) first[1]);
                letter++;
                first[0]--;  
                if (first[0] > 0) {
                    pq.add(first);
                }
            } else {
                if(pq.isEmpty()) return "";
                int[] second = pq.poll();
                sb.append((char) second[1]);
                letter++;
                second[0]--;
                if (second[0] > 0) {
                    pq.add(second);
                }
                pq.add(first);
            }
        }
        return sb.toString();
    }
}