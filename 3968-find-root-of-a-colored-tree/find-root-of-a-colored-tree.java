class Solution {
    public int findColoredRoot(int[][] edges, String colors) {
        List<List<Integer>> l=new ArrayList<>();
        int n=colors.length();
        for(int i=0;i<n;i++){
            l.add(new ArrayList<>());
        }
        for(int[] e:edges){
            int u=e[0];
            int v=e[1];
            l.get(u).add(v);
            l.get(v).add(u);
        }
        for(int root=0;root<n;root++){
            if(l.get(root).size()>2)continue;
            if(check(root,l,colors,n)){
                return root;
            }
        }
        return -1;
    }
    public boolean check(int root,List<List<Integer>> l,String colors,int n){
        boolean[] vis=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        // vis[0]=true;
        int start=getidx(colors.charAt(root));
        q.offer(root);
        vis[root]=true;
        int d=0;

        while(!q.isEmpty()){
            int size=q.size();
            int exp=(start+d)%3;
            // if(node==n-1)break;
            // Set<Character> set=new HashSet<>();
            for(int i=0;i<size;i++){
                int node=q.poll();
                if(getidx(colors.charAt(node)) != exp){
                    return false;
                }
                int child=0;
                for(int nei:l.get(node)){
                    if(!vis[nei]){
                        vis[nei]=true;
                        q.offer(nei);
                        child++;
                    }

                }
                if(child>2){return false;}

            }
            d++;
        }
        return true;
    }
    public int getidx(char c){
        if(c=='R')return 0;
        if(c=='B')return 1;
        return 2;
    }
}