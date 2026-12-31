import java.util.*;
class demo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // Add the element
        list.add(10);
        list.add(20);
        list.add(30);

        // Set
        System.out.println(list.set(1, 50));
        // Access
        System.out.println(list.get(2));
        System.out.println(list.get(1));

        // Remove by index
        list.remove(0);
        System.out.println(list);

        // Remove by value 
        list.remove(Integer.valueOf(30));
        System.out.println(list);

        // Contains
        System.out.println(list.contains(10));
        System.out.println(list.contains(50));

        // indexOf
        System.out.println(list.indexOf(50));

    }
}
