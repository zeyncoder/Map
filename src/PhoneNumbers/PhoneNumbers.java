package PhoneNumbers;

import java.util.HashMap;
import java.util.Map;

public class PhoneNumbers {
    public static void main(String[] args) {
        HashMap<String, String> info = new HashMap<>();
        info.put("Zeyn", "0517413144");
        info.put("Jack", "0557513071");
        info.put("John", "0517031272");
        info.put("Chis", "0514313013");
        info.put("Daniel","0707513775");
        System.out.println(info.get("Zeyn"));

        if (info.containsKey("Jack")){
            System.out.println("Jack " + info.get("Jack"));
        }
info.put("Zeyn","0707412144");
        info.remove("John");


        for(Map.Entry<String, String> entry : info.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }



    }

