public class AlternateNumbersSum {
    static void main(String[] args) {
        int[] arr = {9,10,-1,6,7,3};
        int n = arr.length;
        int maxSum = 0; int tempSum = 0;
        for(int i=1;i<arr.length-1;i++)
        {
            tempSum = arr[i-1] + arr[i+1];
            maxSum = Math.max(maxSum,tempSum);
        }
        /*
        int evenSize = (n%2 == 0)? (n/2):(n/2+1);
        int oddSize = n/2+1;
        int[] evenArr = new int[evenSize] ;
        int[] oddArr = new int[oddSize];
        int evenIndex = 0;
        for(int i=0;i<n;i=i+1) {
            if(i%2 == 0) {
                evenArr[evenIndex++] = arr[i];}
        }
        int oddIndex = 0;
        for(int i=1;i<n;i=i+1) {
            if(i%2 == 1) {
                oddArr[oddIndex++] = arr[i];}
        }
        int maxEvenSum = Integer.MIN_VALUE;
        int maxOddSum = Integer.MIN_VALUE;
        int tempOdd = 0;
        int tempEven = 0;
        for(int i=0;i<evenArr.length-1;i++) {
            tempEven = evenArr[i] + evenArr[i+1];
            if(tempEven > maxEvenSum) {
                maxEvenSum = tempEven;}
        }
        for(int i=0;i<oddArr.length-1;i++) {
            tempOdd = oddArr[i] + oddArr[i+1];
            if(tempOdd > maxOddSum) {
                maxOddSum = tempOdd;}
        }
        if(maxOddSum > maxEvenSum) {
            System.out.println(maxOddSum);}
        else {
            System.out.println(maxEvenSum);} */
        System.out.println(maxSum);
    }
}
