//  [Bài tập] Tính Tổng Các Số Chẵn và Tổng Các Số Lẻ Trong Mảng 2 Chiều

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số hàng (rows): ");
        int rows = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập số cột (cols): ");
        int cols = Integer.parseInt(sc.nextLine());

        int[][] matrix = new int[rows][cols];

        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("Phần tử tại [%d][%d]: ", i, j);
                matrix[i][j] = Integer.parseInt(sc.nextLine());
            }
        }

        int sumEven = 0;
        int sumOdd = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] % 2 == 0) {
                    sumEven += matrix[i][j];
                } else {
                    sumOdd += matrix[i][j];
                }
            }
        }

        System.out.println("----------------------------");
        System.out.println("Tổng các số chẵn trong mảng: " + sumEven);
        System.out.println("Tổng các số lẻ trong mảng: " + sumOdd);

        sc.close();
    }
}