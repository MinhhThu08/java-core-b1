import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        // If-Else
        int tuoiTieuChuan = 18;

        Scanner sc = new Scanner(System.in);


        System.out.println("Nhap tuoi:");
        int tuoi = sc.nextInt();
//        if (tuoi >= tuoiTieuChuan){
//            System.out.println("Nguoi lon");
//        }else{
//            System.out.println("tre con");
//        }

        // Switch-Case:
//        switch (tuoi){
//            case 18:
//                System.out.println("em 18");
//                break;
//            case 23:
//                System.out.println("em dien");
//                break;
//            case 50:
//                System.out.println("em gia");
//        }
        // ? :
        System.out.println("Tuoi em la tuoi: " + ((tuoi%2==0)?"chan":"le"));

    }
}
