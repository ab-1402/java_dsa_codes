import java.nio.channels.Pipe.SourceChannel;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;;

public class BFS {
    int vir;
    LinkedList<Integer> graph[];
    BFS(int virtices){
        this.vir=virtices;
        this.graph=new LinkedList[vir];
        for(int i=0;i<virtices;i++){
            this.graph[i]=new LinkedList<>();
        }


    }
    void DfsTraversal(int start){
        boolean[] visited=new boolean[vir];
        System.out.print("Dfs Traversal start from Virtex"+start+" :");
        helper(visited,start);
        System.out.println();
    }
    void helper(boolean[] visited,int v){
        visited[v]=true;
        System.out.print(v+"=>");
        for(int i:graph[v]){
            if(!visited[i]){
                helper(visited, i);
            }

        }

    }
    void bfsTraversal(int strat){
        boolean[] visited=new boolean[vir];
        Queue<Integer> queue=new LinkedList() ;
        System.out.print("BFS Traversal STrated from virtex "+strat+" :");
        visited[strat]=true;
        queue.offer(strat);

        while (!queue.isEmpty()) {
            int current=queue.poll();
            System.out.print(current+"=>");

            for(int i:graph[current]){
                if(!visited[i]){
                    visited[i]=true;
                    queue.offer(i);
                }

            }

            
        }
        System.out.println();


    }

    void addEdge(int src, int dest){
        graph[src].add(dest);
        graph[dest].add(src);
    }
    void printGraph(){
        for(int i=0;i<graph.length;i++){
            System.out.print("Virtex "+i+" :");
            for(int j:graph[i]){
                System.out.print(j+"=>");
            }
            System.out.println();
            
        }
    }
    public static void main(String[] args) {
        BFS graph=new BFS(5);
         graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.printGraph();
        graph.bfsTraversal(0);
        graph.DfsTraversal(0);
       

        
        
    }


    
}
