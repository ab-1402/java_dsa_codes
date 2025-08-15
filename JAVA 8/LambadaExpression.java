import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class LambadaExpression {
    public static void main(String[] args) {
        List<Integer> li=new ArrayList<>();
        li.add(10);
        li.add(10);
        li.add(40);
        li.forEach(item->System.out.println(item));

        li.stream()
            .map(String::valueOf)
            .filter(s->s.startsWith("1"))
            .forEach(System.out::print);


        List<String> list=new LinkedList<>();
        list.add("ABHAY");
        list.add("SANDIP");
        list.add("Borsae");

        List<String> list1=list.stream()
            .filter(s->s.startsWith("A" ))
            .map(String::toLowerCase)
            .collect(Collectors.toList());

            System.out.println(list1);


        List<Integer> arr=new ArrayList<>();
        arr.add(3);
        arr.add(88);
        arr.add(20);
        arr.add(5);
        arr.add(87);
        arr.add(17);
        arr.stream()
            .filter(s->{
                int flag=0;
                for(int i=2;i<Math.sqrt(s);i++){
                    if(s%i==0){flag=1;}
                  }
                  if(flag==0) return true;
                  return false;

            })
            .sorted()
            .forEach(System.out::println);


            

        



        
        
    }

}
