package Arrays;
import java.util.Arrays;
public class SortZeroesOnesTwo {
    public static void sortAll(int[] nums) {
     /*  int countZeros  = 0;
        int countOnes = 0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i] == 0)
            {
                countZeros++;
            }
            else if(nums[i] == 1)
            {
                countOnes++;
            }
        }
        int index  = 0;
        while(countZeros-- > 0) nums[index++] = 0;
        while(countOnes-- > 0) nums[index++] =1;
        while(index<nums.length) nums[index++]=2;
        */

        //Ducth National Flag Alorithm
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                mid++;
                low++;

            } else if (nums[mid] == 1) {
                mid++;
            } else {
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;
                high--;
            }
        }
    }
    static void main() {
        int[] nums = {1, 0, 2, 1, 0};
        sortAll(nums);
        System.out.println(Arrays.toString(nums));
    }
}
