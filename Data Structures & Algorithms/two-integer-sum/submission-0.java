class Solution {
    public int[] twoSum(int[] nums, int target) {
        int otherHalf; 
        int min = 0;
        int max = 0;
        for(int i = 0; i < nums.length; i++){
            otherHalf = target - nums[i];
            for(int j = 0; j < nums.length; j++){
                
                if(i == j){
                    
                    continue;
                }
                
                if(nums[j]== otherHalf){
                   min = Math.min(i,j);
                   max = Math.max(i,j);
                }
            }
        }
        
        return new int[] {min, max};
    }
}
