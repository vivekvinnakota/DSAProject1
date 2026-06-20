import java.util.*;

public class DijkstraTravel {

    static final int V = 5;

    static int minDistance(
            int dist[],
            boolean spt[]) {

        int min = Integer.MAX_VALUE;
        int index = -1;

        for(int v=0;v<V;v++) {

            if(!spt[v] && dist[v] <= min) {
                min = dist[v];
                index = v;
            }
        }

        return index;
    }

    public static void main(String[] args) {

        int graph[][] = {
                {0,10,0,30,100},
                {10,0,50,0,0},
                {0,50,0,20,10},
                {30,0,20,0,60},
                {100,0,10,60,0}
        };

        int dist[] = new int[V];
        boolean spt[] = new boolean[V];

        Arrays.fill(dist,Integer.MAX_VALUE);

        dist[0]=0;

        for(int count=0;
            count<V-1;
            count++) {

            int u=minDistance(dist,spt);

            spt[u]=true;

            for(int v=0;v<V;v++)

                if(!spt[v]
                        && graph[u][v]!=0
                        && dist[u]!=Integer.MAX_VALUE
                        && dist[u]+graph[u][v]
                        < dist[v])

                    dist[v]=dist[u]
                            + graph[u][v];
        }

        System.out.println(
                "Shortest Distance = "
                        + dist[4]);
    }
}