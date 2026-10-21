package StreamsProblems;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseString16 {
    static void main() {
        String str = "Java Concept Of The Day";
        String reversed = Arrays.stream(str.split(" ")).map(s -> new StringBuilder(s).reverse()).collect(Collectors.joining(" "));
        System.out.println(reversed);
    }
}
