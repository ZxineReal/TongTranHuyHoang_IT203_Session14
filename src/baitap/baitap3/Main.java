package baitap.baitap3;

import java.util.HashSet;
import java.util.Set;

public class Main {
    static void main() {
        Set<String> A = new HashSet<>();
        Set<String> B = new HashSet<>();

        A.add("Aspirin");
        A.add("Caffeine");
        A.add("Paracetamol");

        B.add("Penicillin");
        B.add("Aspirin");

        Set<String> diUng = new HashSet<>();
        diUng.addAll(A);
        diUng.retainAll(B);
        System.out.print("Cảnh báo dị ứng: ");
        for (String element : diUng) {
            System.out.print(element);
            System.out.print(" ");
        }
        System.out.println();

        Set<String> anToan = new HashSet<>();
        anToan.addAll(A);
        anToan.removeAll(B);
        System.out.print("Thành phần an toàn: ");
        for (String element : anToan) {
            System.out.print(element);
            System.out.print(" ");
        }
    }
}
