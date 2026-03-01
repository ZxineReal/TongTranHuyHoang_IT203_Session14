package baitap.baitap4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    static void main() {
        List<String> list = new ArrayList<>();
        list.add("Cúm A");
        list.add("Sốt xuất huyết");
        list.add("Cúm A");
        list.add("Covid-19");
        list.add("Cúm A");
        list.add("Sốt xuất huyết");

        TreeMap<String, Integer> thongKe = new TreeMap<>();
        for (String element : list) {
            if(thongKe.containsKey(element)) {
                thongKe.put(element, thongKe.get(element) + 1);
            } else {
                thongKe.put(element, 1);
            }
        }

        for (Map.Entry<String, Integer> entry : thongKe.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}
