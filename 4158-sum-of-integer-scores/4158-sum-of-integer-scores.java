class Solution {
    public int score(int a){
        int [] fre  = new int[10];
        int total = 0;
        while(a > 0){
            int b = a % 10;
            fre[b]++;
            a= a/10;
        }
       // System.out.println(Arrays.toString(fre));
        for(int  i = 0 ; i < 10 ; i++)
        {
            if(fre[i] >= 2){
                 total = total + (i * fre[i]);
            }
        }
        return total;
    }
    public int scoresSum(int[] nums) {
        int sum = 0;
        for(int  i = 0 ; i < nums.length ; i++)
        {
            sum = sum + score(nums[i]);
        }
        return sum;
        
    }
}