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
        
    }
}
