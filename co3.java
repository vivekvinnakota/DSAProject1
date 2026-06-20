import java.util.*;

public class TravelFlowBFS {

    public static void main(String[] args) {

        int V = 5;

        LinkedList<Integer>[] graph =
                new LinkedList[V];

        for(int i=0;i<V;i++)
            graph[i]=new LinkedList<>();

        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);
        graph[2].add(4);

        boolean visited[] =
                new boolean[V];

        Queue<Integer> q =
                new LinkedList<>();

        q.add(0);
        visited[0]=true;

        while(!q.isEmpty()) {

            int city=q.poll();

            System.out.print(city+" ");

            for(int n:graph[city]) {

                if(!visited[n]) {

                    visited[n]=true;
                    q.add(n);
                }
            }
        }
    }
}