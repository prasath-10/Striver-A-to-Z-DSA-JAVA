class Solution {
    public int longestValidSubarray(int[] nums) {
        HashSet<Long> sc = new HashSet<>();
        int max = 0 ; 
        long  sum = 0;
        for(int  i = 0 ; i < nums.length ; i++)
        {
            sc.clear();
            sum = 0;
            for(int j = i ; j < nums.length ; j++)
            {
                sc.add((long)nums[j]);
                sum = sum + nums[j];
                if(sum % (j - i + 1) == 0 && !sc.contains(sum/(j - i + 1))){
                    max = Math.max(max , j - i + 1);
                }
            }
        }
        return max;
        
    }
}