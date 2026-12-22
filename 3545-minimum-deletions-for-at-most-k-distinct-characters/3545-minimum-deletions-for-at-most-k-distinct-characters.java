class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] a = new int[26];
        for(int i = 0; i<n; i++){
            a[s.charAt(i)-'a']++;
        }
        
        Arrays.sort(a);
      int  ind = 25;
        int sum = 0;
      while(k-- != 0){
       sum += a[ind--];
      }
       
       return n-sum;
    }
}