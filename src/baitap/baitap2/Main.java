package baitap.baitap2;

import java.util.*;

public class Main {
    static void main() {
        Map<String, String> list = new HashMap<>();
        list.put("T01", "Paracetamol");
        list.put("T02", "Ibuprofen");
        list.put("T03", "Panadol");
        list.put("T04", "Aspirin");
        list.put("T05", "Triptans");

        System.out.println("Nhập mã thuốc: ");
        Scanner sc = new Scanner(System.in);
        String id = sc.nextLine();

        if (list.containsKey(id)) {
            System.out.println("Tên thuốc: " + list.get(id));
        } else {
            System.out.println("Thuốc không tồn tại");
        }
    }

}
