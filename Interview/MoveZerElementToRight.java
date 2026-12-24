package Interview;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class MoveZerElementToRight {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1,2,0,-3,-2,0,0,8,2);
        List<Integer> result = Stream.concat(
            numbers.stream().filter(n->n!=0),
            numbers.stream().filter(n->n==0)
        )
        .toList();

        System.out.println(result);
    }
}
