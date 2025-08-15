import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AdjancencyList {
    List<List<Integer>> adList;
    AdjancencyList(int Virtices){
        adList=new ArrayList<>();
        for(int i=0;i<Virtices;i++){
            adList.add(new ArrayList<>());
        }

        

    }
    void addEdge(int u,int v){
        adList.get(u).add(v);
        adList.get(v).add(u);
        
            
        }
   

        void printGraph(){
            for(int i=0;i<adList.size();i++){
                System.out.println(i +" => "+ adList.get(i));

            }
        }

        public static void main(String[] args) {
            AdjancencyList graph=new AdjancencyList(5);
            graph.addEdge(0, 1);
            graph.addEdge(0, 4);
            graph.addEdge(1, 2);
            graph.addEdge(1, 3);
            graph.addEdge(1, 4);
            graph.addEdge(2, 3);
            graph.addEdge(2, 4);

            graph.printGraph();


            
        }


    
}
