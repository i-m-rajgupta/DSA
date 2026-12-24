import java.util.*;

class Demo {
    public static HashMap<Integer,Integer> frequency(int[] arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele:arr){
            map.put(ele, map.getOrDefault(ele,0)+1);
        }
        return map;
    }

    public static boolean isValidAnagram(String str1,String str2){
         if(str1.length() != str2.length()){
            return false;
         }

         HashMap<Character,Integer> map = new HashMap<>();
         str1 = str1.toLowerCase();
         str2 = str2.toLowerCase();
         for(int i = 0;i<str1.length();i++){
            char ch = str1.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
         }
         for(int i=0;i<str2.length();i++){
            char ch = str2.charAt(i);
            if(map.containsKey(ch)){
             if(map.get(ch) == 1){
                 map.remove(ch);
             }else{
                map.put(ch, map.get(ch)-1);
             }
            }else{
                return false;
            }
         }
         return map.isEmpty();
    }

    public static boolean TwoSum(int[] arr,int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<arr.length;i++){
            int ele = arr[i];
            int complement = target- arr[i];
            if(map.containsKey(complement)){
                    return true;
            }
             map.put(ele,map.getOrDefault(ele, 0)+1);
        }
        return false;
    }

    public static char firstUnique(String str){
        str = str.toLowerCase();
         char[] ch = str.toCharArray();
         HashMap<Character,Integer> map = new HashMap<>();
         for(char ele : ch){
            map.put(ele, map.getOrDefault(ele, 0)+1);
         }
         for(char ele:ch){
            if(map.get(ele) == 1){
                return ele;
            }
         }
         return ' ';
    }

     public static  int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele:nums1){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int ele:nums2){
           if(map.containsKey(ele)){
            list.add(ele);
            int freq = map.get(ele);
            if(freq  >1){
               map.put(ele,freq-1);
            }else{
                map.remove(ele);
            }
            
           }
        }
        int res[] = new int[list.size()];
        for(int i=0;i<res.length;i++){
            res[i] = list.removeFirst();
        }
        return res;
    }

    public static boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char first = s.charAt(i);
            char second = t.charAt(i);

            if (map1.containsKey(first) && map1.get(first) != second) {
                return false;
            }

            if (map2.containsKey(second) && map2.get(second) != first) {
                return false;
            }

            map1.put(first, second);
            map2.put(second, first);
        }

        return true;
    }
    public static  int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele:nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        for(int ele:nums){
            if(map.get(ele)>nums.length/2){
                return ele;
            }
        }
        return -1;
    }


    
    public static  List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();
        for(String s:strs){
            char ch[] = s.toCharArray();
            Arrays.sort(ch);
            String sorted = String.valueOf(ch);
            if(!map.containsKey(sorted)){
                List<String> list = new ArrayList<>();
                list.add(s);
                map.put(sorted,list);
            }else{
                List<String> list = map.get(sorted);
                list.add(s);
                map.put(sorted,list);
            }
        }
        for(Map.Entry<String,List<String>> entry : map.entrySet()){
            res.add(entry.getValue());
        }
      return res;   
    }
 
    public static  int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        for(int ele:nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        for(int key:map.keySet()){
            int freq = map.get(key);
            pq.add(new int[]{freq,key});
            if(pq.size()>k){
                pq.poll();
            }
        }
        int[] res = new int[k];
        for(int i=0;i<k;i++){
            res[i] = pq.poll()[1];
        }
        return res;
    } 
    public static int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {

            sum += num;

            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
    public static void print(int arr[]){
        for(int ele:arr){
           System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Hashmap
        // Count frequency of each element in an Array
       System.out.println(frequency(new int[]{9,8,7,7,2,8,6}));

       // Valid Anagram
         System.out.println(isValidAnagram("Silent", "listen"));
         System.out.println(isValidAnagram("Racecar", "carrace"));

        //  Two Sum
        System.out.println(TwoSum(new int[]{7,8,3,6,4,9}, 13));

        // First Unique Character in String 
        System.out.println(firstUnique("swiss"));

        // Intersection of Two Array
         print(intersect(new int[]{1,5,3,5,9},new int[]{5,9,5,3}));

        //  Isomorphic String
         System.out.println(isIsomorphic("egg", "add"));
         System.out.println(isIsomorphic("f11","b12"));

        //  Majority Element
          System.out.println(majorityElement(new int[] {5,4,4,4}));
           System.out.println(majorityElement(new int[] {5,4,4,5}));

        // Group Anagrams
        System.out.println(groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));

        // Top K Frequent Elements
         print(topKFrequent(new int[]{1,1,1,2,2,3}, 2));
        print(topKFrequent(new int[]{1,1,1,2,2,3}, 1));
         print(topKFrequent(new int[]{1,1,1,2,2,3}, 3));

        //  Maximum Subarray
        System.out.println(subarraySum(new int[]{1,1,1}, 2
        )
        );
         System.out.println(subarraySum(new int[]{1,2,3}, 3));
    }
}
