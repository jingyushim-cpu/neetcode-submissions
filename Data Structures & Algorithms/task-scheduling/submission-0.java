class Solution {
    public int leastInterval(char[] tasks, int n) {
        int count = 0;
        int[] table = new int[26];

        int max = 0;

        for(char task : tasks){
            table[task - 'A']++;
            if(table[task - 'A'] > max) max = table[task - 'A'];
        }

        int maxCount = 0;

        for(int t : table){
            if(t == max) maxCount++;
        }

        int intervals = (max - 1) * (n + 1) + maxCount;

        return Math.max(tasks.length, intervals);
    }
}