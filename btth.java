package ss05;

import java.util.Scanner;

public class btth {
    static String[] names = new String[100];
    static int count = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            showMenu();
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        System.out.println("Danh sách MSSV:");
                        for (int i = 0; i < count; i++) {
                            System.out.println(i + ": " + names[i]);
                        }
                    }
                    break;
                case 2:
                    if (count >= names.length) {
                        System.out.println("danh sach da day!");
                    } else {
                        System.out.print("Nhap MSSV moi: ");
                        String newName = scanner.nextLine();
                        names[count] = newName;
                        count++;
                        System.out.println("Them thanh cong!");
                    }
                    break;
                case 3:
                    System.out.println("nhap index can cap nhat: ");
                    int indexUpdate = Integer.parseInt(scanner.nextLine());
                    if (indexUpdate < 0 || indexUpdate >= count) {
                        System.out.println("index k hop le");

                    } else {
                        System.out.println("nhap ma sv moi: ");
                        names[indexUpdate] = scanner.nextLine();
                        System.out.println("cap nhat thanh cong!");
                    }
                    break;
                case 4:
                    System.out.print("Nhập index cần xóa: ");
                    int indexDelete = Integer.parseInt(scanner.nextLine());
                    if (indexDelete < 0 || indexDelete >= count) {
                        System.out.println("Index không hợp lệ!");
                    } else {
                        for (int i = indexDelete; i < count - 1; i++) {
                            names[i] = names[i + 1];
                        }
                        names[count - 1] = null;
                        count--;
                        System.out.println("Xóa thành công!");
                    }
                    break;
                case 5:
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    static void showMenu() {
        System.out.println("\n====== QUẢN LÝ MSSV ======");
        System.out.println("1. Hiển thị danh sách MSSV");
        System.out.println("2. Thêm mới MSSV");
        System.out.println("3. Cập nhật MSSV theo index");
        System.out.println("4. Xóa MSSV");
        System.out.println("5. Tìm kiếm MSSV");
        System.out.println("0. Thoát");
    }

}
