package StreamsProblems;

import java.util.Arrays;
import java.util.List;

public class cubeAndFindGreaterThanNumber {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,15,8,4,2,98,32);
        List<Integer> outputList = list.stream().map(e -> e * e * e).filter(i -> i>50).toList();
        System.out.println(outputList);

    }
}
