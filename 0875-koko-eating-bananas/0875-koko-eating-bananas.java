class Solution {
    public int minEatingSpeed(int[] nums, int h) {
        int n = nums.length;
        int low = 1;
        int high = 11;
        for(int i = 0; i<n;i++){
            high = Math.max(high,nums[i]);
        }
     int res = 0;
     while(low <= high){
        int speed = (low+high)/2;
        long time = 0;
        for(int i = 0; i<n;i++){
            time += Math.ceil((double)nums[i]/speed);
        }

        if(time <= h){
            res = speed;
            high = speed -1;
        }else{
            low = speed +1;
        }
     }
     return res;
    }
}