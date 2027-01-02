class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if(piles.length == 0){
            return 0;
        }
        if(h < piles.length){
            return -1;
        }
        int start = 1;
        int end = 0;
        for(int i = 0; i<piles.length; i++){
            end = Math.max(end,piles[i]);
        }
        int ans  = end;
        while(start <= end){
            int mid = start+(end - start)/2;
            if(canFinish(piles, h, mid)){
                ans = mid;
                end= mid-1;
            }
            else{
                start = mid + 1;
            }
            
        }
        return ans;
    }
    public static boolean canFinish(int [] piles, int h , int speed){
        long hoursNeeded = 0;
        for(int i =0 ; i<piles.length ; i++){
            hoursNeeded += (piles[i] + (long)speed  - 1)/speed;
            if(hoursNeeded > h){
                return false;
            }

        }
        return hoursNeeded <= h;
    }
}
