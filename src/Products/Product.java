package Products;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class Product {
    public static void main(String[] args) {

        HashMap<String, Double> hashMap = new HashMap<>();
        ConcurrentHashMap<String, Double> concurrentMap = new ConcurrentHashMap<>();


        hashMap.put("Laptop", 1200.0);
        hashMap.put("Phone", 800.0);
        hashMap.put("Mouse", 25.0);
        hashMap.put("Keyboard", 50.0);
        hashMap.put("Monitor", 300.0);

        concurrentMap.put("Laptop", 1200.0);
        concurrentMap.put("Phone", 800.0);
        concurrentMap.put("Mouse", 25.0);
        concurrentMap.put("Keyboard", 50.0);
        concurrentMap.put("Monitor", 300.0);


        hashMap.put(null, 999.0);
        hashMap.put("Tablet", null);


        try {
            concurrentMap.put(null, 999.0);
        } catch (Exception e) {
            System.out.println("ConcurrentHashMap null key error: " + e);
        }

        try {
            concurrentMap.put("Tablet", null);
        } catch (Exception e) {
            System.out.println("ConcurrentHashMap null value error: " + e);
        }


        System.out.println(" HashMap");
        System.out.println(hashMap);

        System.out.println("ConcurrentHashMap");
        System.out.println(concurrentMap);


    }
}
