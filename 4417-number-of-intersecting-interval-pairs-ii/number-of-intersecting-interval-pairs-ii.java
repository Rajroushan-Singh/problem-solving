class Solution {
    public long countIntersectingIntervals(int[][] intervals) {
        // int n=intervals.length;
        long p=0;
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int[] i:intervals){
            int s=i[0];
            int e=i[1];
            while(!pq.isEmpty() && pq.peek()<s){
                pq.poll();
            }
            p+=pq.size();
            pq.offer(e);
        }
        return p;
    }
}