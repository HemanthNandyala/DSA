package StreamsProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MergeSort11 {
    static void main() {
        int[] a =  { 4, 2, 7, 1 ,4, 2};
        int[] b = { 8, 3, 9, 5 };

        int[] mergedArray = Stream.concat(Arrays.stream(a).boxed(),Arrays.stream(b).boxed()).distinct().sorted(Comparator.reverseOrder()).mapToInt(i->i).toArray();
        System.out.println(Arrays.toString(mergedArray));



//        int[] c = IntStream.concat(Arrays.stream(a),Arrays.stream(b)).sorted().toArray();
//        System.out.println(Arrays.toString(c));

    }
}
