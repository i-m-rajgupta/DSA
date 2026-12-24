import java.util.*;

class Demo{
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        // Put
        map.put(1,"Ujjain");
        map.put(2,"Dewas");
        map.put(1,"Indore");
        System.out.println(map);

        // Get
        System.out.println(map.get(1));
        System.out.println(map.get(3));

        // getOrDefault
        System.out.println(map.getOrDefault(4, "Unknown"));

        // containsKey
        System.out.println(map.containsKey(1));
        System.out.println(map.containsKey(4));

        // ContainsValue
        System.out.println(map.containsValue("Indore"));
        System.out.println(map.containsValue("Delhi"));

        // remove 
        System.out.println(map.remove(1));
        System.out.println(map);

        map.put(1, "Delhi");
        // keySet
        for(int ele:map.keySet()){
         System.out.println(ele);
        }

        // values
        for(String ele:map.values()){
            System.out.println(ele);
        }

        // EntrySet
        for(Map.Entry<Integer,String> entry :  map.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        } 

        map.putIfAbsent(1, "Delhi");
        map.putIfAbsent(3, "Ujjain");
        System.out.println(map);

        // replace
        map.replace(1, "Katni");
        map.replace(5, "Dehradun");
        System.out.println(map);

        // clear
        map.clear();

        // size
        System.out.println(map.size());
        
        // isEmpty
        System.out.println(map.isEmpty());
       
    }
}