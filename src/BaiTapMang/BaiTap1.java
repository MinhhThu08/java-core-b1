package BaiTapMang;

public class BaiTap1 {
    //a. Tính tổng các phần tử trong mảng.
    public static int total(int[] a1){
        int sum = 0;
        for (int i = 0; i<a1.length; i++){
            sum += a1[i];
        }
        return sum;

    }
    //b. Tính hiệu các phần tử trong mảng
    public static int minus(int[] b1){
        int hieu = b1[0];
        for (int i = 1; i< b1.length; i++){
            hieu -= b1[i];
        }
        return hieu;
    }
    //c.Tính trung bình cộng các phần tử trong mảng
    public static double average(int[] c1){
        int sum = 0;
        for (int i= 0; i< c1.length; i++){
            sum += c1[i];
        }
        return (double) sum/c1.length;
    }
    //d.Tìm giá trị lớn nhất trong mảng.
    public static int max(int[] d1) {
        int max = d1[0];
        for (int i = 1; i < d1.length; i++) {
            if (max < d1[i]) {
                max = d1[i];
            }
        }
        return max;
    }
    //e. Tìm giá trị nhỏ nhất trong mảng.
    public static int min(int[] e1) {
        int min = e1[0];
        for (int i = 1; i < e1.length; i++) {
            if (min > e1[i]) {
                min = e1[i];
            }
        }
        return min;
    }
    //f.Sắp xếp mảng từ bé đến lớn.
    public static void sortAscending(int[] f1){

        for (int i = 0; i < f1.length - 1; i++){
            for (int j = 0; j < f1.length - i - 1; j++ ){
                if (f1[j] > f1[j+1] ){
                    int temp = f1[j];
                    f1[j] = f1[j+1];
                    f1[j+1] = temp;
                }
            }
        }
    }
    public static void sortDescending(int[] h1){
        for (int i = 0; i < h1.length - 1; i++ ){
            for (int j = 0; j < h1.length - i - 1; j++){
                if (h1[j] < h1[j+1]){
                    int temp = h1[j];
                    h1[j] = h1[j+1];
                    h1[j+1] = temp;
                }
            }
        }

    }

    public static void main(String[] args) {
        int [] a = {12, 3, 15, 22, 5, 31, 9, 31, 17};

        System.out.println("a.Tổng của mảng là: " + total(a));
        System.out.println("b.Hiệu của mảng là: " + minus(a));
        System.out.println("c.Trung bình cộng của mảng là: " + average(a));
        System.out.println("c.Trung bình cộng của mảng là: " + (double) total(a)/a.length);
        System.out.println("d.Giá trị lớn nhất của mảng là: " + max(a));
        System.out.println("e.Giá trị nhỏ nhất của mảng là: " + min(a));
        sortAscending(a);
        System.out.println("f.Mang da sap xep be den lon: ");
        for (int s : a){
            System.out.print(s + " ");
        }
        sortDescending(a);
        System.out.println("\ng.Mang da sap xep giam dan: ");
        for (int g : a){
            System.out.print(g + " ");
        }

        System.out.println("Phần tử lớn thứ hai là: " + a[1]);
    }
}
