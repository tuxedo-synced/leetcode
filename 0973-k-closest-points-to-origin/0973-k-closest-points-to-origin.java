class Solution {

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> res = new PriorityQueue(
            (a,b) -> {
                int[] at = (int[]) a ;
                int[] bt = (int[]) b ;
                int d1 = at[0]*at[0] + at[1]*at[1];
                int d2 = bt[0]*bt[0] + bt[1]*bt[1];
                return Integer.compare(d2,d1);
            }
        );
        for(int[] point : points){
            res.offer(point);
            if(res.size() > k){
                res.poll();
            }
        }
        int[][] ans = new int[k][2];
        for(int[] a : ans){
            int[] temp = res.poll();
            a[0] = temp[0];
            a[1] = temp[1];
        }
        return ans;
    }
}