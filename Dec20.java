import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

class demo {
    public static  ArrayList<Integer> reverse(ArrayList<Integer> list){
      int left =0;
      int right = list.size()-1;
      while (left<right) {
        int temp = list.get(left);
        list.set(left, list.get(right));
        list.set(right,temp);
        left++;
        right--;
      }
      return list;
    }

    public static  ArrayList<Integer> removeDuplicates(ArrayList<Integer> list){
       HashSet<Integer> set = new HashSet<>();
       ArrayList<Integer> res = new ArrayList<>();
       for(int n:list){
        if(set.add(n)){
            res.add(n);
        }
       }
       return res;
    }

    public static ArrayList<Integer> intersection(ArrayList<Integer> list1,ArrayList<Integer> list2){
        HashSet<Integer> set = new HashSet<>(list1);
        ArrayList<Integer> res = new ArrayList<>();
        for(int num:list2){
            if(set.contains(num) && !res.contains(num)){
                res.add(num);
            }
        }
        return res;
    }
    public static ArrayList<Integer>  merge(ArrayList<Integer> list1,ArrayList<Integer> list2){
        ArrayList<Integer> res = new ArrayList<>();
        int i =0,j=0;
        while (i<list1.size() && j<list2.size()) {
            if(list1.get(i) < list2.get(j)){
                res.add(list1.get(i));
                i++;
            }else{
                res.add(list2.get(j));
                j++;
            }
        }

        while (i < list1.size()) {
            res.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            res.add(list2.get(j));
            j++;
        }
        return res;
    }

    public static ArrayList<Integer> moveZero(ArrayList<Integer> list){
        int slow =0;
        for(int fast=0;fast<list.size();fast++){
            if(list.get(fast) != 0){
                list.set(slow++, list.get(fast));
            }
        } 
        while (slow < list.size()) {
            list.set(slow++, 0);
        }
        return list;
    }

    public static List<List<Integer>> generate(int numRows){
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0;i<numRows;i++){
            List<Integer> row = new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0||j==i){
                    row.add(1);
                }else{
                    row.add(res.get(i-1).get(j-1)+res.get(i-1).get(j));
                }
            }
            res.add(row);
        }
        return res;
    }

    public static  List<Integer> spiralOrder(int[][] matrix){
        List<Integer> res = new ArrayList<>();
        int top=0,bottom = matrix.length-1;
        int left = 0,right = matrix[0].length-1;
        while (top <= bottom && left <= right) {
            for(int i = left;i<=right;i++){
                res.add(matrix[top][i]);
            }
            top++;
            
            for(int i = top;i<=bottom;i++){
                res.add(matrix[i][right]);
            }
            right--;
            if(top<= bottom){
            for(int i = right;i>=left;i--){
                res.add(matrix[bottom][i]);
            }
        
            bottom--;
        }
           if (left <= right) {
            for(int i = bottom;i>=top;i--){
                res.add(matrix[i][left]);
            }
            left++;
           }
            
        } 
        return res;
    }
    public static void main(String[] args) {
        // Reverse an arraylist
        System.out.println(reverse(new ArrayList<>(Arrays.asList(10,20,30,40,50))));
 
        // Removes an duplicate elements
        System.out.println(removeDuplicates(new ArrayList<>(Arrays.asList(10,30,30,10,50))));

        // Find common elements between two arraylists
        System.out.println(intersection(new ArrayList<>(Arrays.asList(10,20,30,40)), new ArrayList<>(Arrays.asList(20,30,50))));

        // Merge sorted list
        System.out.println(merge(new ArrayList<>(Arrays.asList(10,50,60)), new ArrayList<>(Arrays.asList(10,30))));

        // Move all zero to the end
       System.out.println(moveZero(new ArrayList<>(Arrays.asList(10,20,0,30,40,0,60))));
  
    //    Pascal Triangle
        System.out.println(generate(5));

        // Spiral order
        System.out.println(spiralOrder(new int[][]{{1,2,3},{4,5,6},{7,8,9}}));
    }
}
