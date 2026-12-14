
// import java.util.*;

// class Solution {

//     public int longestCycle(int[] edge) {

//         int n = edge.length;

//         int[] visited = new int[n];
//         int[] position = new int[n];

//         Arrays.fill(position, -1);

//         int maxLength = -1;

//         for (int i = 0; i < n; i++) {

//             if (visited[i] != 0)
//                 continue;

//             ArrayList<Integer> path = new ArrayList<>();
//             int curr = i;

//             while (curr != -1 && visited[curr] == 0) {

//                 visited[curr] = 1;
//                 position[curr] = path.size();

//                 path.add(curr);

//                 curr = edge[curr];
//             }

//             if (curr != -1 && visited[curr] == 1) {

//                 int cycleLength = path.size() - position[curr];

//                 maxLength = Math.max(maxLength, cycleLength);
//             }

//             for (int node : path) {
//                 visited[node] = 2;
//                 position[node] = -1;
//             }
//         }

//         return maxLength;
//     }
// }
class Solution {
    public int longestCycle(int[] edge) {
        int n = edge.length;
        int[] visitTime = new int[n];
        int maxLength = -1;
        int time = 1;

        for (int i = 0; i < n; i++) {
            if (visitTime[i] != 0) continue;

            int startTime = time;
            int curr = i;

            while (curr != -1 && visitTime[curr] == 0) {
                visitTime[curr] = time++;
                curr = edge[curr];
            }

            if (curr != -1 && visitTime[curr] >= startTime) {
                maxLength = Math.max(maxLength, time - visitTime[curr]);
            }
        }

        return maxLength;
    }
}