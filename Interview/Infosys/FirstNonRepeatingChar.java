package Interview.Infosys;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class FirstNonRepeatingChar {
    public static void main(String[]args){
        String input="swiss";
        
        Character result = input.chars()
             .mapToObj(c->(char)c)
             .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
             .entrySet()
             .stream()
             .filter(n->n.getValue()==1)
             .findFirst()
             .map(n->n.getKey())
             .orElse(null);
        System.out.println(result+" "+input.indexOf(result));


    }
}
