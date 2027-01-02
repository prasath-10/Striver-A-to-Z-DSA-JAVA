class Solution {
    public int secondHighest(String s) {
        List<Integer> ans = new ArrayList<>();
        for(int  i = 0 ; i < s.length() ; i++)
        {
             char ch = s.charAt(i);
             if(Character.isDigit(ch)){
                  int num = ch - '0';
                 if(!ans.contains(num)){
                    ans.add(num);
                 }
                 
             }
        }
      
        Collections.sort(ans);
        System.out.println(ans);
        return ans.size() >= 2 ? ans.get(ans.size() - 2) : -1;

        
    }
}