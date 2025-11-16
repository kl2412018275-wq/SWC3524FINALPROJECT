import java.util.*;

public class MaritimeReliefRouteOptimization {

    // Distance Matrix
    static int[][] distanceMatrix = {
        {0, 15, 25, 35},
        {15, 0, 30, 28},
        {25, 30, 0, 20},
        {35, 28, 20, 0}
    };

    // Location Names
    static String[] locations = {
        "Port A", "Port B", "Relief Center C", "Relief Center D"
    };

    // ============================================================
    //  DYNAMIC PROGRAMMING TSP (FULLY FIXED)
    // ============================================================
    public static String dynamicProgrammingTSP(int[][] dist) {
        int n = dist.length;
        int VISITED_ALL = (1 << n) - 1;

        int[][] memo = new int[n][1 << n];
        String[][] paths = new String[n][1 << n];

        // Initialize memo + paths
        for (int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1);
            Arrays.fill(paths[i], "");
        }

        int minCost = dynamicProgrammingTSPHelper(0, 1, dist, memo, VISITED_ALL, paths);

        String finalPath = locations[0] + paths[0][1];

        return "Dynamic Programming TSP Route: " + finalPath +
               " | Total Distance: " + minCost + " nm";
    }

    // ============================================================
    //  Recursive DP Helper
    // ============================================================
    private static int dynamicProgrammingTSPHelper(int pos, int mask,
                                                   int[][] dist, int[][] memo,
                                                   int VISITED_ALL, String[][] paths) {

        if (mask == VISITED_ALL) {
            paths[pos][mask] = " -> " + locations[0];
            return dist[pos][0];
        }

        if (memo[pos][mask] != -1)
            return memo[pos][mask];

        int minCost = Integer.MAX_VALUE;
        String bestPath = "";

        for (int city = 0; city < dist.length; city++) {
            if ((mask & (1 << city)) == 0) {

                int newMask = mask | (1 << city);

                int cost = dist[pos][city] +
                           dynamicProgrammingTSPHelper(city, newMask, dist,
                           memo, VISITED_ALL, paths);

                if (cost < minCost) {
                    minCost = cost;
                    bestPath = " -> " + locations[city] + paths[city][newMask];
                }
            }
        }

        paths[pos][mask] = bestPath;
        memo[pos][mask] = minCost;

        return minCost;
    }

    // ============================================================
    // MAIN METHOD (BlueJ uses this automatically)
    // ============================================================
    public static void main(String[] args) {
        System.out.println(dynamicProgrammingTSP(distanceMatrix));
    }
}
