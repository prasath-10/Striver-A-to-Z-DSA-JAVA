class Solution {
    public double extremumRatioSum(int[] nums) {
        int max = 0;
        int min = Integer.MAX_VALUE;
        double sum = 0;
        for(int  i = 0 ; i < nums.length ; i++)
        {
            max = 0;
            min = Integer.MAX_VALUE;
            for(int  j = i ; j < nums.length ;j++)
            {
                max = Math.max(max , nums[j]);
                min = Math.min(min , nums[j]);
                sum = sum + ((double)max/min);
            }
        }
        return sum;
        
    }
}