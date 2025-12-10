import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name;

        System.out.println("Nhập tên: ");
        name = sc.nextLine();

        System.out.println("Nhập tuổi: ");
        int tuoi = sc.nextInt();

        System.out.println("Tên: " + name + "Tuổi: "+ tuoi);
    }
}
