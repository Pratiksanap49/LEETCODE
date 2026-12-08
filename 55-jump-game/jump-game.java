class Solution {
    public boolean canJump(int[] nums) {
        
        int maxReach = 0 ;
        int n = nums.length;

        for(int i = 0 ; i < nums.length ; i++){

            if( i > maxReach){
                return false;
            }
            maxReach = Math.max(maxReach , i+nums[i]);

            if(maxReach >=n-1) return true;
        }
        return true;
    }
}