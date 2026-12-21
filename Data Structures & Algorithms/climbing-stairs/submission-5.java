class Solution {
    public int climbStairs(int n) {
        int one = 1;
        int two = 2;

        if(n < 3) return n;

        for(int i = 3; i <= n; i++){
            int curr = one + two;
            one = two;
            two = curr;
        }

        return two;
    }
}
