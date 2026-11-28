class Solution {
    public long[] earliestActivationTimes(int n, int[][] edges, int[] requiredSignals) {
        // long[] curr=new long[n];
        // long[] time=new long[n];
        List<List<int[]>> l=new ArrayList<>();
        for(int i=0;i<n;i++){
            l.add(new ArrayList<>());
        }
        for(int[] e:edges){
            int u=e[0];
            int v=e[1];
            int d=e[2];
            l.get(u).add(new int[]{v,d});
        }
        PriorityQueue<long[]> pq=new PriorityQueue<>(
            (a,b)->Long.compare(a[1],b[1])
        );
        long[] ans=new long[n];
        long[] count=new long[n];
        Arrays.fill(ans,-1);
        boolean[] active=new boolean[n];
        active[0]=true;
        ans[0]=0;
        for(int[] nei:l.get(0)){
            pq.offer(new long[]{nei[0],nei[1]});
        }
        // int k=0;
        // boolean[] done=new boolean[n];
        while(!pq.isEmpty()){
            long[] currnode=pq.poll();
            int node=(int)currnode[0];
            long t=currnode[1];
            // count[node]++;
            if(active[node])continue;
            count[node]++;
            if(count[node]>=requiredSignals[node]){
                active[node]=true;
                ans[node]=t;
                for(int[] nei:l.get(node)){
                    pq.offer(new long[]{nei[0],t+nei[1]});
                }
            }
            
        }
        return ans;
    }
}