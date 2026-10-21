package Arrays;

import java.util.Arrays;

public class ProductOfArrayItself
{
    static void main() {
        int[] nums = {1, 2, 3, 4};
        int[] arr = productExceptSelf(nums);
        System.out.println(Arrays.toString(arr));
    }
    public static int[] productExceptSelf(int[] nums)
    {
        int n = nums.length;
        int[] res = new int[n];

        // Pass 1: Calculate left prefix products
        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            res[i] = leftProduct;
            leftProduct *= nums[i]; // Accumulate product for the next index
            System.out.println("left res[i] : " + res[i] + " and  i is  " + i);
            System.out.println("Left product " + leftProduct);
        }
        System.out.println(Arrays.toString(res


          ));

        // Pass 2: Calculate right suffix products and multiply with left products
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            res[i] *= rightProduct;
            rightProduct *= nums[i]; // Accumulate product for the previous index
            System.out.println("right res[i] : " + res[i] + " and i is  " + i);
            System.out.println("Right product " + rightProduct);
        }
        return res;
    }
}
