import java.util.*;
class Demo{
     public static  int[] runningSum(int[] nums) {
        int[] prefix = new int[nums.length];
        prefix[0] = nums[0];
        for(int i=1;i<prefix.length;i++){
            prefix[i] = nums[i]+prefix[i-1];
        }
        return prefix;
    }
    
    public static int pivotIndex(int[] nums) {
        int totalSum = 0;
        int leftSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];

            if (leftSum == rightSum) {
                return i;
            }

            leftSum += nums[i];
        }

        return -1;
    }

    public static  int largestAltitude(int[] gain) {
        int altitude = 0;
        int maxAltitude = 0;

        for (int i = 0; i < gain.length; i++) {
            altitude += gain[i];
            maxAltitude = Math.max(maxAltitude, altitude);
        }

        return maxAltitude;
    }

    public static void print(int[] arr){
        for(int i=0;i<arr.length;i++){
           System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

     public static int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            int total = (i + 1) * (n - i);

            int oddCount = (total + 1) / 2;

            sum += arr[i] * oddCount;
        }

        return sum;
    }
    
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        // Step 1: Calculate prefix products
        ans[0] = 1;

        for (int i = 1; i < n; i++) {
            ans[i] = ans[i - 1] * nums[i - 1];
        }

        // Step 2: Calculate suffix products
        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            ans[i] = ans[i] * suffix;
            suffix *= nums[i];
        }

        return ans;
    }
   

    public static  int numSubarraysWithSum(int[] nums, int goal) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int count = 0;

        map.put(0, 1);

        for (int i = 0; i < nums.length; i++) {

            sum += nums[i];

            if (map.containsKey(sum - goal)) {
                count += map.get(sum - goal);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }

      public static  int findMaxLength(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        // Prefix sum 0 exists before the array starts
        map.put(0, -1);

        for (int i = 0; i < nums.length; i++) {

            // Convert 0 to -1 and 1 to +1
            if (nums[i] == 0) {
                sum -= 1;
            } else {
                sum += 1;
            }

            if (map.containsKey(sum)) {

                int len = i - map.get(sum);

                maxLen = Math.max(maxLen, len);

            } else {

                map.put(sum, i);

            }
        }

        return maxLen;
    }
        public static  int subarraysDivByK(int[] nums, int k) {
        int[] freq = new int[k];
        freq[0] = 1;

        int sum = 0;
        int count = 0;

        for (int num : nums) {
            sum += num;

            int rem = sum % k;

            if (rem < 0) {
                rem += k;
            }

            count += freq[rem];

            freq[rem]++;
        }

        return count;
    }

    public static void main(String[] args){
        // Ruuning Sum of Array
         print(runningSum(new int[]{1,2,3,4}));

        //  Range Sum Query
        NumArray obj = new NumArray(new int[]{5,8,6,9,3,2,-5});
        System.out.println(obj.sumRange(5, 6));
      System.out.println(  obj.sumRange(2, 6));

    //   Find Pivot Index
    System.out.println(pivotIndex(new int[]{1,7,3,6,5,6}));

    // Find the highest altitude
    System.out.println(largestAltitude(new int[]{2,6,5,9,8,-1,-5}));

    // Sum all odd length subarray
    System.out.println(sumOddLengthSubarrays(new int[]{1,5,7,8,9}));

    // Product Except Itself
    print(productExceptSelf(new int[]{7,2,8,6,9}));

    // Contigous array
    System.out.println(findMaxLength(new int[]{1,0,1,0,0,0}));

    // Binary Subarray Sum
    System.out.println(numSubarraysWithSum(new int[] {0,1,0,0,1,0}, 1));

    // subarray sum divided by k
    subarraysDivByK(new int[]{7,9,6,3,6,7}, 5);
 
    // Range sum query 2d
    NumMatrix obj1 = new NumMatrix(new  int[][]{{1,2,3},{4,5,6}});
     System.out.println(obj1.sumRegion(0, 0, 1, 2));
    }
}
class NumArray {
    int prefix[];
    public NumArray(int[] nums) {
        prefix = new int[nums.length];
        prefix[0] = nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i] = prefix[i-1]+nums[i];
        }
    }
    
    public int sumRange(int left, int right) {
        int sum = prefix[right] - ((left>0)?prefix[left-1]:0);
        return sum;
    }
}
class NumMatrix {

    private int[][] prefix;

    public NumMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        prefix = new int[m + 1][n + 1];

        // Build 2D prefix sum
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                prefix[i][j] = matrix[i - 1][j - 1]
                        + prefix[i - 1][j]
                        + prefix[i][j - 1]
                        - prefix[i - 1][j - 1];
            }
        }
    }

    public int sumRegion(int row1, int col1,
                         int row2, int col2) {

        row1++;
        col1++;
        row2++;
        col2++;

        return prefix[row2][col2]
                - prefix[row1 - 1][col2]
                - prefix[row2][col1 - 1]
                + prefix[row1 - 1][col1 - 1];
    }
}

