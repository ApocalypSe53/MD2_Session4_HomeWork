//  [Bài tập] Quản lý điểm số sinh viên\

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng sinh viên: ");
        int n = Integer.parseInt(sc.nextLine());
        float[] diemArr = new float[n];
        boolean daSapXep = false;

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
            diemArr[i] = Float.parseFloat(sc.nextLine());
        }

        int choice;
        do {
            System.out.println("\n--- MENU QUẢN LÝ ĐIỂM ---");
            System.out.println("1. Xem tất cả điểm");
            System.out.println("2. Sắp xếp điểm");
            System.out.println("3. Tìm kiếm điểm");
            System.out.println("4. Thống kê điểm");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("\nDanh sách điểm số:");
                    for (float d : diemArr) System.out.print(d + "  ");
                    System.out.println();
                    break;

                case 2:
                    System.out.println("1. Sắp xếp tăng dần (Selection Sort)");
                    System.out.println("2. Sắp xếp giảm dần (Bubble Sort)");
                    int sortChoice = Integer.parseInt(sc.nextLine());
                    if (sortChoice == 1) {
                        for (int i = 0; i < n - 1; i++) {
                            int minIdx = i;
                            for (int j = i + 1; j < n; j++) {
                                if (diemArr[j] < diemArr[minIdx]) minIdx = j;
                            }
                            float temp = diemArr[minIdx];
                            diemArr[minIdx] = diemArr[i];
                            diemArr[i] = temp;
                        }
                        daSapXep = true;
                        System.out.println("Đã sắp xếp tăng dần.");
                    } else {
                        for (int i = 0; i < n - 1; i++) {
                            for (int j = 0; j < n - 1 - i; j++) {
                                if (diemArr[j] < diemArr[j + 1]) {
                                    float temp = diemArr[j];
                                    diemArr[j] = diemArr[j + 1];
                                    diemArr[j + 1] = temp;
                                }
                            }
                        }
                        daSapXep = false; // Nhị phân chỉ dùng cho mảng tăng dần trong ví dụ này
                        System.out.println("Đã sắp xếp giảm dần.");
                    }
                    break;

                case 3:
                    System.out.print("Nhập giá trị điểm cần tìm: ");
                    float x = Float.parseFloat(sc.nextLine());
                    System.out.println("1. Tìm kiếm tuyến tính");
                    System.out.println("2. Tìm kiếm nhị phân (Yêu cầu mảng tăng dần)");
                    int searchChoice = Integer.parseInt(sc.nextLine());

                    if (searchChoice == 1) {
                        int pos = -1;
                        for (int i = 0; i < n; i++) {
                            if (diemArr[i] == x) {
                                pos = i;
                                break;
                            }
                        }
                        System.out.println(pos != -1 ? "Tìm thấy tại vị trí: " + pos : "Không tìm thấy");
                    } else {
                        if (!daSapXep) {
                            System.out.println("Vui lòng sắp xếp tăng dần trước khi tìm nhị phân!");
                        } else {
                            int l = 0, r = n - 1, res = -1;
                            while (l <= r) {
                                int mid = l + (r - l) / 2;
                                if (diemArr[mid] == x) { res = mid; break; }
                                if (diemArr[mid] < x) l = mid + 1;
                                else r = mid - 1;
                            }
                            System.out.println(res != -1 ? "Tìm thấy tại vị trí: " + res : "Không tìm thấy");
                        }
                    }
                    break;

                case 4:
                    float sum = 0, max = diemArr[0], min = diemArr[0];
                    int countAboveAvg = 0;
                    for (float d : diemArr) {
                        sum += d;
                        if (d > max) max = d;
                        if (d < min) min = d;
                    }
                    float avg = sum / n;
                    for (float d : diemArr) if (d >= 5.0) countAboveAvg++;

                    System.out.println("\n--- THỐNG KÊ ---");
                    System.out.printf("Điểm trung bình: %.2f\n", avg);
                    System.out.println("Điểm cao nhất: " + max);
                    System.out.println("Điểm thấp nhất: " + min);
                    System.out.println("Số SV đạt (>=5.0): " + countAboveAvg);
                    break;

                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);

        sc.close();
    }
}