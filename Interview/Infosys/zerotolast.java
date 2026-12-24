package Interview.Infosys;

import java.util.Arrays;
import java.util.stream.IntStream;

public class zerotolast {
    public static void main(String[] args){
        int arr[] ={1,0,3,0,5,0,7};

        int result[] = IntStream.concat(Arrays.stream(arr).filter(n->n!=0),Arrays.stream(arr).filter(n->n==0))
        .toArray();

        System.out.println(Arrays.toString(result));

        //Option 2

        int index = 0;
        int output[] = new int[arr.length];

        for(int a:arr){
            if(a!=0){
            output[index] = a;
            index++;
            }
        }

        for (int a : arr) {
            if (a == 0) {
                output[index++] = a;
            }
        }

        System.out.println(Arrays.toString(output));
    }
}
