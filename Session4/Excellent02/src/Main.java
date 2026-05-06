//  [Bài tập] Quản lý lương nhân viên

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng nhân viên: ");
        int n = Integer.parseInt(sc.nextLine());
        double[] salaries = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập lương nhân viên thứ " + (i + 1) + ": ");
            salaries[i] = Float.parseFloat(sc.nextLine());
        }

        int choice;
        do {
            System.out.println("\n--- HỆ THỐNG QUẢN LÝ LƯƠNG ---");
            System.out.println("1. Xem danh sách lương");
            System.out.println("2. Sắp xếp lương");
            System.out.println("3. Tìm kiếm lương");
            System.out.println("4. Thống kê lương");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("\nDanh sách lương hiện tại:");
                    for (int i = 0; i < n; i++) {
                        System.out.printf("NV %d: %.2f | ", i, salaries[i]);
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.println("1. Sắp xếp tăng dần (Selection Sort)");
                    System.out.println("2. Sắp xếp giảm dần (Bubble Sort)");
                    int sortType = Integer.parseInt(sc.nextLine());
                    if (sortType == 1) {
                        for (int i = 0; i < n - 1; i++) {
                            int minIdx = i;
                            for (int j = i + 1; j < n; j++) {
                                if (salaries[j] < salaries[minIdx]) minIdx = j;
                            }
                            double temp = salaries[minIdx];
                            salaries[minIdx] = salaries[i];
                            salaries[i] = temp;
                        }
                        System.out.println("Đã sắp xếp tăng dần.");
                    } else {
                        for (int i = 0; i < n - 1; i++) {
                            for (int j = 0; j < n - 1 - i; j++) {
                                if (salaries[j] < salaries[j + 1]) {
                                    double temp = salaries[j];
                                    salaries[j] = salaries[j + 1];
                                    salaries[j + 1] = temp;
                                }
                            }
                        }
                        System.out.println("Đã sắp xếp giảm dần.");
                    }
                    break;

                case 3:
                    System.out.print("Nhập giá trị lương cần tìm: ");
                    double target = Float.parseFloat(sc.nextLine());
                    int foundIdx = -1;
                    for (int i = 0; i < n; i++) {
                        if (salaries[i] == target) {
                            foundIdx = i;
                            break;
                        }
                    }
                    if (foundIdx != -1) {
                        System.out.println("Tìm thấy lương " + target + " tại vị trí nhân viên số: " + foundIdx);
                    } else {
                        System.out.println("Không tìm thấy giá trị lương yêu cầu.");
                    }
                    break;

                case 4:
                    double total = 0;
                    double max = salaries[0];
                    double min = salaries[0];

                    for (double s : salaries) {
                        total += s;
                        if (s > max) max = s;
                        if (s < min) min = s;
                    }

                    double average = total / n;
                    int countAboveAvg = 0;
                    for (double s : salaries) {
                        if (s > average) countAboveAvg++;
                    }

                    System.out.println("\n--- KẾT QUẢ THỐNG KÊ ---");
                    System.out.printf("Tổng lương: %.2f\n", total);
                    System.out.printf("Lương trung bình: %.2f\n", average);
                    System.out.println("Lương cao nhất: " + max);
                    System.out.println("Lương thấp nhất: " + min);
                    System.out.println("Số nhân viên có lương trên trung bình: " + countAboveAvg);
                    break;

                case 0:
                    System.out.println("Đã thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        } while (choice != 0);

        sc.close();
    }
}