import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Test2 {

    //list of integers [[1 2],[ 2 3 4 5] ,[6 5] ]. Get distinct in list delimitted by a comma
    public static void main(String[] args) {
        List<List<Integer>> numLists = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(2, 3, 4, 5), Arrays.asList(6, 5));
        String distinctNumList = numLists.stream()
                .flatMap(l -> l.stream()
//                        .flatMapToInt(i -> IntStream.of(i))
//                        .boxed()
//                        .distinct()
                        )
                .distinct()
                .map(i -> "" + i)
                .collect(Collectors.joining(","));

        System.out.println(distinctNumList);
    }
}
