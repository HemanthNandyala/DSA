package Arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class LeadersInArray {

        public static List<Integer> leaders(int[] nums) {
            List<Integer> list = new ArrayList<>();

            int n = nums.length;

            int maxNumber = nums[n-1];
            list.add(maxNumber);
            for(int i=n-2;i>=0;i--)
            {

                if(maxNumber < nums[i])
                {
                    maxNumber = nums[i];
                    list.add(nums[i]);
                }
            }
            Collections.reverse(list);
        /*
       for(int i=nums)
        for(int i=0;i<n-1;i++)
        {
            boolean isLeader = true;
            for(int j=i+1;j<n;j++)
            {
                if(nums[i] < nums[j])
                {
                    isLeader= false;
                    break;
                }
            }
            if(isLeader == true)
            {
                list.add(nums[i]);
            }
        }
        list.add(nums[n-1]); */
            return list;

        }

    static void main() {
        int[] nums = {1, 2, 5, 3, 1, 2};
        List<Integer> list  = leaders(nums);
        System.out.println(list);
    }
}
