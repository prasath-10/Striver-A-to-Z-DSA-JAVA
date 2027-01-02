class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        int[] visit = new int[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        visit[source] = 1;
        List<List<Integer>> list = new ArrayList<>();

        for(int i = 0 ; i < n ; i++)
        {
            list.add(new ArrayList<>());
        }

        for(int [] a : edges){
            int u = a[0];
            int v = a[1];

            list.get(u).add(v);
            list.get(v).add(u);
        }
        while(q.size() > 0){
            int des = q.poll();

            if(des == destination){
                return true;
            }
            for(int e : list.get(des)){
                if(visit[e] == 0){
                    q.add(e);
                    visit[e] = 1;
                }
            }
        }
        return false;


    }
}