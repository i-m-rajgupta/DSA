import java.util.*;
class Demo {
    public static int sell(int[] arr){
       int maxProfit = 0;
       boolean isBought = false;
       int buy = 0;
       for(int i = 0;i<arr.length;i++){
            if(i != arr.length-1 && arr[i]<arr[i+1]){
             isBought = true;
              if(arr[i] <arr[buy]){
               buy = i;
              }
             }
          if(isBought && maxProfit < arr[i] - arr[buy]){
             maxProfit = Math.max(maxProfit, arr[i]-arr[buy]);
          }
       }
       return maxProfit;
    }

    public static int Subarray(int[] arr){
         int maxSum =0 ,sum= 0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
            maxSum = Math.max(maxSum, sum);
            if(sum <0){
                sum = 0;
            }
        }
        return  maxSum;
        }

        public static void printSubarray(int[] arr){
            int maxSum = 0,sum = 0;
            int left = 0,right=0;
            for(int i =0;i<arr.length;i++){
                sum += arr[i];
                if(maxSum < sum){
                    maxSum = sum;
                    right = i;
                }
                if(sum<0){
                    sum = 0;
                    left = i;
                }
            }
            System.out.println("Maximum sum "+maxSum+" Left index "+left+" Right index "+right);
        }

        public static int maximumCostSubstring(String s, String chars, int[] vals) {
        if( s.equals(' ')){
            return 0;
        }
        int maxSum = 0,sum = 0;
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<chars.length();i++){
            map.put(chars.charAt(i),vals[i]);
        }
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                sum += map.get(ch);
            }else{
                sum += (ch-'a'+1);
            }
            maxSum = Math.max(maxSum,sum);
            if(sum<0){
                sum =0;
            }
        }
        return maxSum;
    }


    public  static  int maxAbsoluteSum(int[] nums) {
        int sum = 0;
        int maxSum = 0;
        int minSum = 0;

        for (int num : nums) {
            sum += num;

            maxSum = Math.max(maxSum, sum);
            minSum = Math.min(minSum, sum);
        }

        return maxSum - minSum;
    }

    public static  int maxProduct(int[] nums) {
        int maxProduct =1;
        int minProduct = 1;
        int ans = Integer.MIN_VALUE;
        for(int ele:nums){
            if(ele<0){
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            minProduct = Math.min(ele,ele*minProduct);
            maxProduct = Math.max(ele,ele*maxProduct);
            ans = Math.max(ans,maxProduct);
        }
        return ans;
    }

    public static int maxSubarraySumCircular(int[] nums) {

        int totalSum = 0;

        int maxSum = 0;
        int minSum = 0;

        int maxAns = nums[0];
        int minAns = nums[0];

        for (int num : nums) {

            maxSum = Math.max(num, maxSum + num);
            maxAns = Math.max(maxAns, maxSum);

            minSum = Math.min(num, minSum + num);
            minAns = Math.min(minAns, minSum);

            totalSum += num;
        }

        if (maxAns < 0) {
            return maxAns;
        }

        return Math.max(maxAns, totalSum - minAns);
    }

     public static int maximumSum(int[] arr) {
        int noDelete = arr[0];
        int oneDelete = arr[0];
        int ans = arr[0];
        for(int i=1;i<arr.length;i++){
            int num =  arr[i];
            int prevNoDelete = noDelete;
            noDelete = Math.max(num,num+noDelete);
            oneDelete = Math.max(oneDelete+num,prevNoDelete);
            ans =   Math.max(ans,Math.max(noDelete,oneDelete)); 
        }
        return ans;
    }
        public static int kConcatenationMaxSum(int[] arr, int k) {
        int mod = 1000000007;
        long totalSum = 0;

        for (int num : arr) {
            totalSum += num;
        }

        long maxSum = 0;
        long currSum = 0;
        if (k == 1) {
            long curr = 0;
            maxSum = 0;

            for (int num : arr) {
                curr = Math.max(0, curr + num);
                maxSum = Math.max(maxSum, curr);
            }

            return (int)(maxSum % mod);
        }

        for (int i = 0; i < 2 * arr.length; i++) {
            currSum = Math.max(0, currSum + arr[i % arr.length]);
            maxSum = Math.max(maxSum, currSum);
        }


        if (totalSum > 0) {
            maxSum += (long)(k - 2) * totalSum;
        }

        return (int)(maxSum % mod);
    }
    
    public static  int maximumsSplicedArray(int[] nums1, int[] nums2) {

        int sum1 = 0;
        int sum2 = 0;

        for (int i = 0; i < nums1.length; i++) {
            sum1 += nums1[i];
            sum2 += nums2[i];
        }

        int max1 = kadane(nums2, nums1);
        int max2 = kadane(nums1, nums2);

        return Math.max(sum1 + max1, sum2 + max2);
    }

    public static  int kadane(int[] a, int[] b) {

        int curr = 0;
        int max = 0;

        for (int i = 0; i < a.length; i++) {

            int diff = a[i] - b[i];

            curr = Math.max(0, curr + diff);

            max = Math.max(max, curr);
        }

        return max;
    }

    public static void main(String[] args) {
        // Best Time to Buy and Sell Stock
         System.out.println(sell(new int[]{7,1,5,3,6,4}));
         System.out.println(sell(new int[] {7,6,4,3,1}));

        //  Maximum Subarray
        System.out.println(Subarray(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
        System.out.println(Subarray(new int[]{5,4,-1,7,8}));
        System.out.println(Subarray(new int[]{1}));

        // Print Maximum Subarray
    printSubarray(new int[]{-2,1,-3,4,-1,2,1,-5,4});
      printSubarray(new int[]{5,4,-1,7,8});
        printSubarray(new int[]{1});

        // Find the substring with maximum cost  
        System.out.println(maximumCostSubstring("abcdba", "ad", new int[]{-2,-3}));
        System.out.println(maximumCostSubstring("abc", "abc", new int[]{-1,5,-1}));

        // Maximum Absolute Sum of Any Subarray
        System.out.println(maxAbsoluteSum(new int[]{-2,8,-5,9,-7,-4}));

        // Max Product Subarray
      System.out.println(maxProduct(new int[]{2,-2,5,-4}));

    //   Maximum Sum Circular Subarray
       System.out.println(maxSubarraySumCircular(new int[]{5,-3,5}));
        System.out.println(maxSubarraySumCircular(new int[]{-5,-3,-5}));

        // Maximum Subarray With one deletion 
        System.out.println(maximumSum(new int[]{-1,-1,-1,-1}));
        System.out.println(maximumSum(new int[]{3,-2,0,4}));

        // K-Concatentation Max Sum
        System.out.println(kConcatenationMaxSum(new int[]{3,-2,1}, 5));
        System.out.println(kConcatenationMaxSum(new int[]{1,-2,1}, 5));

        // Maximum Score of Spliced Array
     System.out.println(maximumsSplicedArray(new int[]{60,60,60}, new int[]{10,90,20}));

    }
}
