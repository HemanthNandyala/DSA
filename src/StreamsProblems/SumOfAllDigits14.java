package StreamsProblems;

import java.util.Arrays;
import java.util.stream.Collectors;

public class SumOfAllDigits14 {
    static void main() {
        int num=234;
        int  sum = Arrays.stream(String.valueOf(num).split("")).mapToInt(Integer::parseInt).reduce(0,((a, b) ->(a+b)));
        int  sum1 = Arrays.stream(String.valueOf(num).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sum);
        System.out.println(sum1);
    }
}
