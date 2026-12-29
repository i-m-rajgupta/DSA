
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
    
    public static void main(String[] args){
        // Ruuning Sum of Array
         print(runningSum(new int[]{1,2,3,4}));

        //  Range Sum Query
        NumArray obj = new NumArray(new int[]{5,8,6,9,3,2,-5});
        System.out.println(obj.sumRange(5, 6));
      System.out.println(  obj.sumRange(2, 6));

    //   Find Pivot Index
    System.out.println(pivotIndex(new int[]{1,7,3,6,5,6}));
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
