package StreamsProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortStringListOnLength {
    static void main() {
        List<String> inputList = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");
        List<String> outputList = inputList.stream().   sorted(Comparator.comparing(String::length)).toList();
        System.out.println(outputList);
    }
}
