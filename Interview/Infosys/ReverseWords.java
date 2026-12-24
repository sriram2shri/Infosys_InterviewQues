package Interview.Infosys;

public class ReverseWords {
    public static void main(String[] args){
        String input = "Java is very important";
        
        String[] words = input.split(" ");

        for(int i=words.length -1;i>=0;i--){
                System.out.print(words[i]+" ");
        }

    }
}
