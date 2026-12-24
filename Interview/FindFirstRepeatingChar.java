package Interview;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class FindFirstRepeatingChar {
    public static void main(String[] args){
        String s = "Java Stream API is very good concept";
       Character result =  s.chars()
         .mapToObj(n->(char)n)
         .collect(Collectors.groupingBy(n->n,LinkedHashMap::new,Collectors.counting()))
         .entrySet()
         .stream()
         .filter(n->n.getValue()>1)
         .findFirst()
         .map(n->n.getKey())
         .orElse(null);

    System.out.println(result);

    }
}
