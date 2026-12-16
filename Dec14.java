import java.util.*;
class Demo {
    public static String reverse(String str){
        if(str == null || str.length() <=1){
            return str;
        }

        char[] ch = str.toCharArray();
        int left=0,right = str.length()-1;
        while (left<right) {
            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
        }
        return new String(ch);
    }

    public static boolean isPalindrome(String str){
        if(str == null || str.length() <= 1){
            return true;
        }
        char[] ch = str.toCharArray();
        int left = 0,right = str.length()-1;
        while (left < right) {
            if(ch[left] != ch[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    } 

    public static int[] moveZeroesFirst(int[] arr){
        if(arr == null || arr.length <= 1 ){
            return arr;
        }

        int slow = arr.length-1;
        for(int fast = arr.length-1;fast >=0;fast--){
          if(arr[fast] != 0){
            arr[slow] = arr[fast];
            slow--; 
          }
        }

        while (slow >= 0) {
            arr[slow] = 0;
            slow--;
        }
        return  arr;
    }

    public static int[] moveZeroesLast(int[] arr){
        if(arr == null || arr.length <= 1){
            return arr;
        }
        int slow = 0;
        for(int fast = 0;fast<arr.length;fast++){
            if(arr[fast] != 0){
                arr[slow] = arr[fast];
                slow++;
            }
        }
        while (slow <= arr.length-1) {
            arr[slow] = 0;
            slow++;
        }
        return arr;
    }

    public static int[] removeDuplicate(int[] arr){
        if(arr == null || arr.length <= 1){
            return arr;
        }

        int slow = 1;
        for(int fast = 0;fast<arr.length-1;fast++){
            if(arr[fast] != arr[fast+1]){
                arr[slow] = arr[fast+1];
                slow++;
            }
        }
        if(slow == arr.length-1){
            return arr;
        }
        int res[] = new int[slow];
        for(int i =0;i<res.length;i++){
            res[i] = arr[i];
        }
        return  res;
    }

    public static int[] squareSorted(int arr[]){
        if(arr == null){
            return null;
        }
        int left = 0;
        int right =arr.length-1;
        int idx = arr.length-1;
        int res[] = new int[arr.length];
        
        while (left <= right) {
            int leftSquare = arr[left]* arr[left];
            int rightSquare = arr[right] * arr[right];

            if(leftSquare > rightSquare){
                res[idx] = leftSquare;
                left++;
            }else{
                res[idx] = rightSquare;
                right--;
            }
            idx--;
        }
        return res;
    }

    public static int[] merge(int[] arr1,int[] arr2){
        if(arr1.length == 0 && arr2.length == 0){
            return null;
        }
        if(arr1.length == 0){
            return arr2;
        }else if(arr2.length == 0){
            return arr1;
        }
        int first = 0,second = 0;
        int k=0;
        int[] temp = new int[arr1.length+arr2.length];
        while (first < arr1.length && second <arr2.length ) {
            if(arr1[first] < arr2[second]){
                temp[k++] = arr1[first++];
            }else{
                temp[k++] = arr2[second++];
            }
        }
        
        while (first < arr1.length) {
            temp[k++] = arr1[first++];
        }
        while (second < arr2.length) {
            temp[k++] = arr2[second++];
        }

        return temp;
    }

    public static int[] twoSum(int arr[],int target){
      int left = 0;
       int right = arr.length-1;
       while (left < right) {
        int sum = arr[left]+arr[right];
        if(sum == target){
            return new int[]{left,right};
        }else if(sum > target){
            right--;
        }else{
            left++;
        }

       }
       return new int[] {-1,-1};
    }

    public static int[] sortColors(int arr[]){
        int low =0,high = arr.length -1;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] == 0){
                low++;
            }else if(arr[i] == 2){
                high--;
            }
        }
        for(int i=0;i<arr.length;i++){
            if(i<low){
                arr[i] = 0;
            }else if(i> high){
                arr[i] = 2;
            }else{
                arr[i] = 1;
            }
        }
        return arr;
    }
   
    public static void swap(int arr[],int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static int[] sortColorsDutch(int arr[]){
        int low =0;
        int mid = 0;
        int high = arr.length-1;
        while (mid <= high) {
            if(arr[mid] == 0){
                swap(arr,low,mid);
                low++;
                mid++;
            }else if(arr[mid] == 1){
                mid++;
            }else{
                swap(arr,mid,high);
                high--;
            }
        }
        return arr;
    }

    public static int mostWater(int[] arr){
       int maxArea = 0,left = 0,right = arr.length-1;
       while (left<right) {
        int height = Math.min(arr[left], arr[right]);
        int width = right - left;
        maxArea = Math.max(maxArea, height*width);
        if(arr[left] < arr[right]){
            left++;
        }else{
            right--;
        }
       }
       return maxArea;
    }

    public static ArrayList<ArrayList<Integer>> threeSum(int[] arr){
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        if(arr == null || arr.length <3){
            return  res;
        }
        Arrays.sort(arr);
        for(int i =0;i<arr.length-2;i++){
            if(i>0 && arr[i] == arr[i-1]){
                continue;
            }
            int left = i+1;
            int right = arr.length-1;
            
            while (left < right) {
                int sum = arr[i]+arr[left]+arr[right];
                    if(sum == 0){
                        ArrayList<Integer> curr = new ArrayList<>();
                         curr.add(arr[i]);
                        curr.add(arr[left]);
                        curr.add(arr[right]);
                        res.add(curr);
                        left++;
                        right--;

                        while (left < right && arr[left] == arr[left-1]) {
                            left++;
                        }
                        while (left<right && arr[right] == arr[right+1]) {
                            right--;
                        }
                    }else if(sum > 0){
                        right--;
                    }else{
                        left++;
                    }
                }
            }   

        return res;
    }

    public static int threeSumClosest(int[] arr,int target){
        Arrays.sort(arr);
        int closestSum = arr[0]+arr[1]+arr[2];
        for(int i =0;i<arr.length-2;i++){
            int left = i+1;
            int right = arr.length-1;

            while (left < right) {
                int sum = arr[i]+arr[left]+arr[right];
                if(Math.abs(target-sum) < Math.abs(target-closestSum)){
                 closestSum = sum;
                }
                if(sum == target){
                    return closestSum;
                }else if(sum > target){
                    right--;
                }else{
                    left++;
                }
            }
        }
        return closestSum;
    }

    public static int rain_water(int[] arr){
        int left =0, right = arr.length - 1;
        int leftMax =0,rightMax=0;
        int water = 0;
        while (left < right) {
            if(arr[left] < arr[right]){
                if(arr[left]>leftMax){
                 leftMax = arr[left];
                }
                water += leftMax - arr[left];
                left++;
            }else{
                if(arr[right]>rightMax){
                 rightMax= arr[right];
                }
                water += rightMax - arr[right];
                right--;
            }
        }
        return  water;
    }
    public static void print(int[] arr){
        for(int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(){
        // Two Pointers in Array
        // Reverse a String
        System.out.println(reverse("hello world"));

        // Valid Palindrome
        System.out.println(isPalindrome("madam"));
        System.out.println(isPalindrome("abba"));

        // Move Zeroes
        print(moveZeroesLast(new int[] {1,0,2,0,3,5,6}));
        print(moveZeroesFirst(new int[] {1,1,1,0,0,2,3}));

        // Remove Duplicates from Sorted array
       print(removeDuplicate(new int[] {1,1,1,2,3,3,4,4,5,5}));

    //    Squares of a Sorted Array
       print(squareSorted(new int[]{-7,-2,1,2,4,11}));
       print(squareSorted(new int[]{-4,-3,1,2,5,6}));

    //    Merge Sorted Array
     print(merge(new int[]{1,2,2,3,4,5}, new int[] {2,3,4,4,5}));

    //  Two Sum ||
    print(twoSum(new int[]{1,2,3,4,5}, 8));
    print(twoSum(new int[]{-1,-2,3,4,5}, 2));

    // Sort Colors
    print(sortColors(new int[]{1,0,2,0,2,1,1}));
    print(sortColorsDutch(new int[]{1,0,2,0,2,1,1}));
    // Containers with most water
     System.out.println(mostWater(new int[]{9,4,5,6,10,7}));

    //  Three Sum
    System.out.println(threeSum(new int[] {-1,0,1,2,-1,-4}));

    // Three Sum Closest
    System.out.println(threeSumClosest(new int[]{1,3,6,9,-2,-5}, 25));

    //Rain water trapping 
    System.out.println(rain_water(new int[]{4,2,0,3,2,5}));
}
}