package Arrays;

import java.util.*;

public class MissingNumbers {
    static void main() {
            int[] arr = { 2, 4, 6, 7, 9 };
          //  int n = Arrays.stream(arr).max().getAsInt();
       List<Integer> missingList =  missing(arr);
        System.out.println(missingList);

    }

    public static List<Integer> missing(int[] arr)
    {
        Set<Integer> set = new HashSet<>();
        for(int i : arr)
        {
            set.add(i);
        }
        List<Integer> missing = new ArrayList<>();
        for(int i=1;i<arr[arr.length-1];i++)
        {
            if(!set.contains(i))
            {
                missing.add(i);
            }
        }
        return missing;
    }

    //If it is for only 1 element missing then we can go for expectedSum-actualSum
    //n*(n+1)/2 will be expected sum and actual sum Arrays.stream(arr).sum()
}
