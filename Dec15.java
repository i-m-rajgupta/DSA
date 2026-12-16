import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

class Demo {

    public static int[] maxSumSubarray(int arr[],int k){
        int left =0;
        int leftMax = -1,rightMax=-1;
        int maxSum = Integer.MIN_VALUE,sum =0;
        for(int i = 0;i<arr.length;i++){
            sum += arr[i];
            
            if((i-left+1) == k){
              if(sum > maxSum){
                maxSum = sum;
                leftMax = left;
                rightMax = i;
            }
            sum -= arr[left++];
            }
        }
        return new int[]{leftMax,rightMax};
    }

    public static int[] maxAvgSubarray(int[] arr,int k){
        int left = 0;
        int leftMax = -1,rightMax =-1;
        double maxAvg = Double.NEGATIVE_INFINITY,sum = 0;
        for(int i =0;i< arr.length;i++){
            sum += arr[i];
            if((i-left+1) == k){
                if(maxAvg < sum/k){
                  maxAvg = sum/k;
                  leftMax = left;
                  rightMax = i;
                }
                sum -= arr[left++];
            }
        }
        return  new int[] {(int)maxAvg,leftMax,rightMax};
    }

    public static int[] negative(int[] arr,int k){
         int[] res = new int[arr.length - k +1];
          Queue<Integer> queue = new LinkedList<>();
         int left = 0,j=0;
         for(int i =0;i<arr.length;i++){
            if(arr[i] < 0){
                queue.add(i);
            }
            if(i-left+1 == k){
                if(!queue.isEmpty()){
                    res[j++] = arr[queue.peek()];
                }else{
                    res[j++] = 0;
                }

                if(!queue.isEmpty() && queue.peek() ==left){
                    queue.poll();
                }
                left++;  
            }
         }
         return res;
    }

    public static int[] distinct(int[] arr,int k){
        HashSet<Integer> set = new HashSet<>();
        int res[] = new int[arr.length-k+1];
        int left =0,j=0;
        for(int i =0;i<arr.length;i++){
            set.add(arr[i]);
            if(i-left+1 == k){
              res[j++] = 
            }
        }
    }
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        // Sliding Window
        // Maximum Sum Subarray of Size K
        print(maxSumSubarray(new int[] {7,2,8,9,1,3}, 2));

        // Maximum Avg Subarray 
        print(maxAvgSubarray(new int[] {7,8,9,6,3,7}, 4));

        // First Negative Integer in every window of size k
        print(negative(new int[] {-7,2,-8,2,5,1,3}, 3));

        // Count Distinct Elements in Every Window

    }
}
