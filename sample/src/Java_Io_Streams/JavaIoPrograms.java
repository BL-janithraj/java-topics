package Java_Io_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class JavaIoPrograms {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5,4,3,2,1,0);
        Predicate<Integer> in = ( num) ->    num % 2==0 ;

        Function<Integer, Integer> fn = (n) -> {
                if (n > 0)
                    return n * 3;
                else
                    return 0;

        };

         Stream <Integer> data  = nums.stream();
       int result =   nums.stream()
//                 .filter((in))
//                 .map(fn)
//                 .sorted()
                 .reduce(1,(a,b) -> a+b);

       System.out.println(result);



        // Optional<Integer> data1 = data.findFirst();
        //  data1.ifPresent(n -> System.out.println(n));

    }
}
