package Arrays;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    static void main() {
        int[] array = {2,4,1,8,9,10};
        int target = 13;
        int[] arr = check(array,target);
        System.out.println(Arrays.toString(arr));

    }
    public static int[] check(int[] arr, int target)
    {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++)
        {
            int number = target-arr[i];
            if(map.containsKey(number))
            {
                return new int[] {map.get(number), i};
            }
            map.put(arr[i],i);
        }
        return new int[] {};
    }
}