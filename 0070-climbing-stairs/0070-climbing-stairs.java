class Solution {
    // int[] total;
    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }

        int x = 1;
        int y = 2;

        for(int i = 3; i <= n; i++) {
            int cur = x + y;
            x = y;
            y =  cur;
        }

        return y;
        // total = new int[n + 1];
        // return trick(n);
    }
    // private int trick(int n){
    //     if(n <= 2) return n;
    //     if(total[n] != 0) return total[n];

    //     total[n] = trick(n - 1) + trick(n - 2);

    //     return total[n];
    // }
}