package baitap.baitap5;

import java.util.Comparator;
import java.util.TreeSet;

public class Main {
    static void main() {
        Comparator<Patient> comparator = new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                if (p1.getSeverity() != p2.getSeverity()) {
                    return p1.getSeverity() - p2.getSeverity();
                } else {
                    return p1.getArrivalTime() - p2.getArrivalTime();
                }
            }
        };

        TreeSet<Patient> list = new TreeSet<>(comparator);

        list.add(new Patient("A", 3, 800));
        list.add(new Patient("B", 1, 815));
        list.add(new Patient("C", 1, 805));

        System.out.println("Thứ tự xử lý:");
        for (Patient p : list) {
            System.out.println(p);
        }
    }
}
