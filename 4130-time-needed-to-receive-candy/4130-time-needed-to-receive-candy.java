class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;
        numChildren++;

        while(true){
            numChildren -= 8;
            numAdults -= 4;

            if(numAdults < 0){
              numChildren += numAdults;
              numAdults = 0;  
            }
            if(numChildren <= 0) break;

            time += 5;
        }
        return time;
    }
}