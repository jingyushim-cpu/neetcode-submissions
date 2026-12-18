class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < numCourses; i++){
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for(int[] pre : prerequisites){
            int subject = pre[0];
            int prere = pre[1];

            graph.get(prere).add(subject);
            indegree[subject]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();

        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        int count = 0;

        while(!queue.isEmpty()){
            int curr = queue.poll();
            count++;

            for(int next : graph.get(curr)){
                indegree[next]--;

                if(indegree[next] == 0){
                    queue.offer(next);
                }
            }
        }

        return count == numCourses;
    }
}
