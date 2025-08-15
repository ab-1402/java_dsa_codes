import java.util.LinkedList;

public class DfsTraversal {
     int virtices;
     LinkedList<Integer> graph[];
    DfsTraversal(int virtices){
        this.virtices=virtices;
        this.graph=new LinkedList[virtices];

        for(int i=0;i<virtices;i++){
            graph[i]=new LinkedList<>();
        }


    }

    public void addEdge(int src, int dest){
        graph[src].add(dest);
        graph[dest].add(src);



    }
    void printGraph(){
        for(int i=0;i<graph.length;i++){
            System.out.print("Virtex"+i+":");
            for(Integer neig:graph[i]){
                System.out.print("=>"+neig);

            }
            System.out.println();
        }
    }

    void Dfs(int start){
        boolean[] visited=new boolean[virtices];
        System.out.print("DFS Start From Vertex="+start +": ");
        helper(start,visited);
        System.out.println();

    }

    void helper(int v,boolean[] visited){
        visited[v]=true;
        System.out.print(v+" ");
        for(int temp: graph[v]){
            if(!visited[temp]){
                helper(temp, visited);
            }

        }


    }
    public static void main(String[] args) {
        DfsTraversal graph=new DfsTraversal(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.printGraph();
        graph.Dfs(0);
    }



    
    
}
