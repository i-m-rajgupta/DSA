import java.util.ArrayList;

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

    //    
}
}