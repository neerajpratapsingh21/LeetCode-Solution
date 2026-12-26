class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();

        int[] a = new int[101];

        for(int i = 0; i < n; i++){
            if(a[bulbs.get(i)] == 0){
                a[bulbs.get(i)] = 1;
            }else{
                a[bulbs.get(i)] = 0;
            }
        }

        List<Integer> res = new ArrayList<>();

        for(int i = 1; i < 101; i++){
            if(a[i] == 1){
                res.add(i);
            }
        }
        return res;
    }
}