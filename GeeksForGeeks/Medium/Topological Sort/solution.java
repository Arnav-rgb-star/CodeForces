class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        int in[] = new int[adj.size()];
        Deque<Integer> q = new ArrayDeque<>();
        
        int v = adj.size();
        for(int i=0;i<v;i++){
            for(int j:adj.get(i)){
                in[j]++;
            }
        }
        
        for(int i=0;i<v;i++){
            if(in[i]==0) q.offer(i);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        
        while(!q.isEmpty()){
            int node = q.poll();
            
            ans.add(node);
            
            for(int i:adj.get(node)){
                in[i]--;
                if(in[i]==0) q.offer(i);
            }
        }
        return ans;
    }
}