public class Bai5 {
    public static int findMin (int[] myArray){
        // {3, 4, 1, 5, 6}
        int min = myArray[0];

        for (int i = 0; i < myArray.length; i++){
            if (myArray[i] < min){
                min = myArray[i];
            }
        }

        return min;
    }

    public static int findMax (int[] myA){
        int max = myA[0];

        for (int i = 0; i < myA.length ; i++){
            if (myA[i] > max){
                max = myA[i];
            }
        }
        return max;
    }

    public static double findAverage (int[] Arr){
        double average = 0;

        int sum = 0;
        for (int i = 0; i < Arr.length; i++){
//            sum = sum + Arr[i];
            sum += Arr[i];
        }
        return (double) sum /Arr.length;

        /**
         * Vòng lặp 1 (i=0): sum = sum + Arr[i] = 0 + 3 = 3
         * Vòng lặp 2 (i=1): sum = sum + Arr[i] = 3 + 4 = 7
         * Vòng lặp 3 (i=2): sum = sum + Arr[i] = 7 + 1 = 8
         * Vòng lặp 4 (i=3): sum = sum + Arr[i] = 8 + 5 = 13
         * Vòng lặp 5 (i=4): sum = sum + Arr[i] = 13 + 6 = 19
         */
    }

    public static void main(String[] args) {
        // Khai báo một mảng số nguyên
        // Mảng luôn cố định trước số lượng phần tử
        int[] mangSoNguyen; // khai báo sai
        int[] mangCoKichThuoc = new int[10];

        int[] mangCoGiaTri = {3, 4, 1, 5, 6};

        // index: 0, 1, 2... n-1 (với n là độ dài của mảng)

        System.out.println("Kich thuoc mang 1: " + mangCoKichThuoc.length);

        for (int i = 0; i < mangCoGiaTri.length; i++){
            System.out.print(mangCoGiaTri[i] + " ");
        }

        // Hướng dẫn dùng For-Each
        for (int result : mangCoGiaTri){
            System.out.print(result + " ");
        }

        System.out.println("\nIndex 2: " + mangCoGiaTri[2]);

        // Gọi hàm tìm min
        System.out.println("Min = " + findMin(mangCoGiaTri));
        System.out.println("Max = " + findMax(mangCoGiaTri));
        System.out.println("Average = " + findAverage(mangCoGiaTri));
    }
}
