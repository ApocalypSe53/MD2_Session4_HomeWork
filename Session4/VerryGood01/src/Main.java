//  [Bài tập] Sắp Xếp Mảng Giảm Dần và Tìm Kiếm Số

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập kích thước mảng: ");
        int n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Phập phần tử thứ " + i + ": ");
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j;
                }
            }
            int temp = arr[maxIdx];
            arr[maxIdx] = arr[i];
            arr[i] = temp;
        }

        System.out.println("\nMảng sau khi sắp xếp giảm dần:");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        System.out.print("\nNhập số nguyên cần tìm: ");
        int x = Integer.parseInt(sc.nextLine());

        int linearResult = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                linearResult = i;
                break;
            }
        }
        System.out.println("Kết quả Linear Search: " +
                (linearResult != -1 ? "Tìm thấy tại vị trí " + linearResult : "Không tìm thấy"));

        int binaryResult = -1;
        int left = 0;
        int right = n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == x) {
                binaryResult = mid;
                break;
            }
            if (arr[mid] > x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("Kết quả Binary Search: " +
                (binaryResult != -1 ? "Tìm thấy tại vị trí " + binaryResult : "Không tìm thấy"));

        sc.close();
    }
}