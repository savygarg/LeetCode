class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int totalCost = 0;
        int edgeUsed = 0;
        boolean[] visited = new boolean[n];
        int[] minDist = new int[n];
        Arrays.fill(minDist,Integer.MAX_VALUE);
        minDist[0] = 0;
        while(edgeUsed < n){
            int currNode = -1;
            int currMinEdge = Integer.MAX_VALUE;
            for(int i = 0; i < n; i++){
                if(!visited[i] && minDist[i] < currMinEdge){
                    currMinEdge = minDist[i];
                    currNode = i;
                }
            }
            visited[currNode] = true;
            totalCost += currMinEdge;
            edgeUsed++;
        for (int nextNode = 0; nextNode < n; nextNode++) {
                if (!visited[nextNode]) {
                    int dist = Math.abs(points[currNode][0] - points[nextNode][0])
                             + Math.abs(points[currNode][1] - points[nextNode][1]);
                    if (dist < minDist[nextNode]) {
                        minDist[nextNode] = dist;
                    }
                }
            }
        }
        return totalCost;
    }
}