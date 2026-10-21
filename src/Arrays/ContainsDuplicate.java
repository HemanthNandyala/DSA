package Arrays;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    static void main() {
        int[] arr= {1,2,3,4,5,3};
        boolean check = contains(arr);
        System.out.println(check);
        int k = 3;
        boolean check1 = nearByDuplicate(arr, k );
        System.out.println(check1);

    }
    public static boolean contains(int[] arr)
    {
        Set<Integer> set = new HashSet<>();
        for(int i:arr)
        {
            if(set.add(i)== false)
            {
                return true;
            }
        }
        return false;
    }

    public static boolean nearByDuplicate(int[] arr, int k)
    {
        HashSet<Integer> window = new HashSet<>();
        for(int i=0;i<arr.length;i++)
        {
            if(i>k)
            {
                window.remove(i-k-1);

            }

            if(window.add(arr[i]) == false)
            {

                return true;
            }

            System.out.println(window);
        }
        return false;
    }
}
