class BusBooking {
    boolean[][] seats;
    int[][] cost;
    int time=0;
    int count=0;
    public BusBooking(int n) {
        seats=new boolean[n][4];
        cost=new int[n][4];
    }
    
    public void toggle(String seat) {
        int c=(seat.charAt(0)-'A');
        int r=Integer.parseInt(seat.substring(1))-1;
        // seats[r][c]!=seats[r][c];
        if(seats[r][c]){
            time-=cost[r][c];
            count--;
            seats[r][c]=false;
            cost[r][c]=0;
        }else{
            int t=1;
            if(c==0 && seats[r][1]){
                t=3;
            }else if(c==3 && seats[r][2]){
                t=3;
            }

            seats[r][c]=true;
            cost[r][c]=t;
            time+=t;
            count++;
        }
    }
    
    public int getTotalTime() {
        return time;
    }
    
    public int getMinTime() {
        return count;
    }
}

/**
 * Your BusBooking object will be instantiated and called as such:
 * BusBooking obj = new BusBooking(n);
 * obj.toggle(seat);
 * int param_2 = obj.getTotalTime();
 * int param_3 = obj.getMinTime();
 */