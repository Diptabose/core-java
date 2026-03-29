import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

public class Streams {

    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 4));


     
        System.out.println(al.stream().allMatch(a -> a > 10));

        System.out.println(al.stream().anyMatch(a -> a < 10));

        System.out.println(al.stream().distinct().toList());


      
        

    }

}
