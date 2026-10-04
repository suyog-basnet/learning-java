import java.util.HashMap;

public class Ch67HashMaps {
    public static void main(String[] args) {
        HashMap<String, Double> map = new HashMap<>();

        map.put("Apple", 0.5);
        map.put("Banana", 0.25);
        map.put("Oraneg", 0.75);
        map.put("coconut", 1.00);

        //System.out.println(map);
        //map.remove("apple");
        // map.get("coconut");
        //map.containsKey("pineapple");
        //map.containsValue(1.00);
        //map.size();

        for(String key:map.keySet()){
            System.out.println(key + " : $" + map.get(key));
        }

    }
}
