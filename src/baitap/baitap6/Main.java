package baitap.baitap6;

import java.util.*;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        List<Patient> list = new ArrayList<>();
        list.add(new Patient("Lan", 20, "Tim mạch"));
        list.add(new Patient("Hùng", 27, "Nội tiết"));
        list.add(new Patient("Mai", 33, "Tim mạch"));

        Map<String, List<Patient>> mapKhoa = new HashMap<>();
        for (Patient p : list) {
            if (!mapKhoa.containsKey(p.getDepartment())) {
                mapKhoa.put(p.getDepartment(), new ArrayList<>());
            }
            mapKhoa.get(p.getDepartment()).add(p);
        }

        System.out.println("Nhập khoa cần xem danh sách: ");
        String department = sc.nextLine();

        if (mapKhoa.containsKey(department)) {
            for (Patient element : list) {
                if (element.getDepartment().equals(department)) {
                    element.displayInfo();
                }
            }
        } else {
            System.out.println("Khoa không tồn tại.");
        }

        String khoaDongNhat = "";
        int max = 0;

        for (String khoa : mapKhoa.keySet()) {
            int size = mapKhoa.get(khoa).size();
            if (size > max) {
                max = size;
                khoaDongNhat = khoa;
            }
        }

        System.out.println("\nKhoa " + khoaDongNhat + " đang đông nhất (" + max + " bệnh nhân)");
    }
}
