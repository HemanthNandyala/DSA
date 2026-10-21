package Sorting;

import java.util.Arrays;

public class MergeSort {
    static void main() {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        int low = 0;
        int high = arr.length-1;
        mergeSort(arr, low , high);
        System.out.println(Arrays.toString(arr));
    }

    public static void mergeSort(int[] arr, int low, int high)
    {
        int mid = low + (high-low)/2;
        if(low>= high)
        {
            return;
        }
        if(low<=high)
        {
           mergeSort(arr, low, mid);
           mergeSort(arr,mid+1, high);
           merge(arr, low, mid, high);
        }
    }
    public static int[]  merge(int[] arr, int low, int mid, int high)
    {
        int left = low;
        int right= mid+1;
        int[] temp = new int[high-low+1];
        int k =0;
        while(left <= mid && right<=high)
        {
            if(arr[left] < arr[right])
            {
                temp[k++] = arr[left++];

            }
            else{
                temp[k++] = arr[right++];
            }
        }

        while(left<=mid){
            temp[k++] = arr[left++];
        }
        while(right<=high){
            temp[k++] = arr[right++];
        }

        for(int i=0;i<temp.length;i++)
        {
            arr[low+i] = temp[i];
        }

return arr;
    }
}
