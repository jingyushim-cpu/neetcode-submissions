class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        int[] indegrees = new int[numCourses];

        for(int[] prere : prerequisites){
            int pre = prere[1];
            int course = prere[0];

            graph.get(pre).add(course);
            indegrees[course]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < numCourses; i++){
            if(indegrees[i] == 0) q.offer(i);
        }

        int count = 0;

        while(!q.isEmpty()){
            int pre = q.poll();
            count++;

            for(int course : graph.get(pre)){
                indegrees[course]--;

                if(indegrees[course] == 0){
                    q.offer(course);
                }
            }
        }

        return count == numCourses;
    }
}
