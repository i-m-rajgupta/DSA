import java.util.*;
class Demo{
    public static void main(String[] args){
        // Create a HashSet and perform basic operations.
        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        System.out.println(set);
        set.add(20);
        System.out.println(set);

        // Contains
        System.out.println("Contains 30 "+set.contains(30));
        System.out.println("Contains 100 "+set.contains(100));

        // Isempty
        System.out.println(set.isEmpty());

        //remove 
        System.out.println(set.remove(30));
        System.out.println(set.remove(100));

        System.out.println(set);
        // size
        System.out.println(set.size());

        // iterator
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        Object[] arr = set.toArray();
        for(Object ele:arr){
         System.out.println(ele);
        }

        // Union 
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1,2,3,4));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3,4,5,6));
        System.out.println("Union "+set1.addAll(set2));
        System.out.println(set1);

        // Set Difference 
        System.out.println("Set Difference "+set1.removeAll(set2) );
        System.out.println(set1);
        
        // Intersection
        set1 = new HashSet<>(Arrays.asList(1,2,3,4));
        set2 = new HashSet<>(Arrays.asList(3,4,5,6));
        System.out.println("Intersection "+set1.retainAll(set2));
        System.out.println(set1);

        // Shallow Copy
        Object copy = set.clone();
        System.out.println(copy);

        set.clear();
        System.out.println(set.isEmpty());
        System.out.println(copy);
    }
}