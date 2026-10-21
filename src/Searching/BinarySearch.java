package Searching;

public class BinarySearch {
    static void main() {
        int[] array = {1, 3, 5, 7, 9, 11, 13, 15};
        int target = 7;
        int targetIndex = binarySearchImpl(array, target);
        System.out.println(targetIndex);
    }
   public static int binarySearchImpl(int[] arr, int target)
   {
       int low =0; int high = arr.length-1;
       int mid = low + (high-low)/2;
       while(low<high)
       {
           if(target > arr[mid])
           {
               high = mid;
           }
           else if(target < arr[mid])
           {
               low = mid+1;
           }
           else {
               return mid;
           }
       }
       return mid;
   }
}
