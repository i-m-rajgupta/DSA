import java.util.*;
class Demo {
    public static boolean containsDuplicates(int arr[]){
       HashSet<Integer> set = new HashSet<>();
       for(int ele:arr){
        if(!set.add(ele)){
         return true;
       }
       }
       return false;
        } 
        public static HashSet<Integer> removeDuplicates(int[] arr){
           HashSet<Integer> set = new HashSet<>();
            for(int ele:arr){
            set.add(ele);
           }
           return set;
        }   

        public static HashSet<Integer> intersection(int arr1[],int[] arr2){
         HashSet<Integer> set = new HashSet<>();
         for(int ele:arr1){
            set.add(ele);
         }
         HashSet<Integer> res = new HashSet<>();
         for(int ele:arr2){
            if(set.contains(ele)){
              res.add(ele);
            }
         }
         return res;
        }

      public static HashSet<Integer> union(int[] arr1,int[] arr2){
        HashSet<Integer> set = new HashSet<>();
        for(int ele:arr1){
            set.add(ele);
        }
        for(int ele:arr2){
            set.add(ele);
        }
        return set;
      }
    
      public static boolean findSquare(int n,HashSet<Integer> set){
        if(n == 1){
            return true;
        }
        int res = 0;
        while (n != 0) {
            int digit = n%10;
            n = n/10;
            res += digit*digit;
        }
        
        if(set.contains(res)){
            return false;
        }else{
        set.add(res);
        }
        return findSquare(res, set);
      }
      public static boolean isHappy(int num){
          HashSet<Integer> set = new HashSet<>();
          return findSquare(num,set);
      }

     public static boolean containsDuplicate(int arr[], int k) {
    HashSet<Integer> set = new HashSet<>();

    for (int i = 0; i < arr.length; i++) {

        if (i > k) {
            set.remove(arr[i - k - 1]);
        }

        if (!set.add(arr[i])) {
            return true;
        }
    }

    return false;
}

      public static boolean twoSum(int arr[],int target){
        HashSet<Integer> set = new HashSet<>();

        for(int ele:arr){
            int complement = target - ele;
            if(set.contains(complement)){
                return true;
            }
           set.add(ele);
        }
        return false;
      }

      public static int countOccurences(int[] arr,int num){
        int count =0;
        for(int ele: arr){
            if(ele == num){
                count++;
            }
        }
        return count;
      }
      public static boolean twoDifference(int arr[],int target){
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<arr.length;i++){
            set.add(arr[i]);
        }
    
        for(int ele:arr){
            int require = ele+target;
            if(set.contains(require) || set.contains(ele-target)){
                if(target != 0 || countOccurences(arr,ele) > 1){
                    return true;
                }
            }
        }
        return false;
      }

      public static int longestConsecutive(int[] arr){
        HashSet<Integer> set = new HashSet<>();
        for(int ele:arr){
            set.add(ele);
        }

        int maxLength = 0;
        for(int ele:set){
            if(!set.contains(ele-1)){
             int length = 1;
             int curr = ele;
        
             while (set.contains(curr+1)) {
                curr++;
                length++;
             }
             if(maxLength <length){
                maxLength = length;
             }
            }
        }
        return maxLength;
      }

      public static int longestSubstring(String str){
           HashSet<Character> set = new HashSet<>();
           char[] ch = str.toCharArray();
           int left = 0;int max = 0;
           for(int i = 0;i<ch.length;i++){
            
             while (set.contains(ch[i])) {
                set.remove(ch[left]);
                left++;
             }
             set.add(ch[i]);
            int length = i-left+1;
            max = Math.max(max, length);
           }
           return max;
      }
   public static void main(){
    // Hashset
    // Contains Duplicate
    System.out.println(containsDuplicates(new int[] {1,2,3,3,4,5}));
    System.out.println(containsDuplicates(new int[] {1,2,3,4}));

    // Removes Duplicates from an Unsorted Array
  System.out.println(removeDuplicates(new int[] {9,3,3,4,5,5,8}));
    System.out.println(removeDuplicates(new int[] {7,8,1,2,3,4}));

    // Intersection of Two Array
    System.out.println(intersection(new int[]{1,2,3,4}, new int[]{4,5,6}));

    // Union of Two Arrays
    System.out.println(union(new int[]{1,2,3}, new int[] {3,4,5}));

    // Happy Number
     System.out.println(isHappy(19));
     System.out.println(isHappy(12));

    //  Contains Duplicate ||
    // Given an integer array nums and an integer k, return true if there are two distinct indices i and j in the array such that nums[i] == nums[j] and abs(i - j) <= k.
    System.out.println("CD"+containsDuplicate(new int[]{7,8,7,2,5}, 2));
     System.out.println(containsDuplicate(new int[]{1,2,3,1}, 2));
    //   Check if a Pair with sum K exists
      System.out.println(twoSum(new int[]{1,5,3,6,9}, 12));

    //  check if a pair with difference k exists
     System.out.println(twoDifference(new int[] {1,2,3,4,6}, 2));
          System.out.println(twoDifference(new int[] {1,2,3,4,6}, 6));

        //   Longest Consecutive Squences 
      System.out.println(longestConsecutive(new int[]{100,200,1,3,4,5}));

    //   Longest Substring without repeating characters 
      System.out.println(longestSubstring("abcabcda"));

} 
}
