package BTVN;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai3 {

    static ArrayList<Integer> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Dữ liệu mẫu ban đầu
        list.add(10);
        list.add(20);
        list.add(30);

        while (true) {
            inMenu();
            int chon = nhapSoNguyen("Mời bạn chọn chức năng (0-6): ");

            switch (chon) {
                case 1:
                    them();
                    break;
                case 2:
                    sua();
                    break;
                case 3:
                    xoa();
                    break;
                case 4:
                    tim();
                    break;
                case 5:
                    sapXep();
                    break;
                case 6:
                    hienThi();
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 0 đến 6.");
            }
        }
    }

    static void inMenu() {
        System.out.println("\n========= QUẢN LÝ DANH SÁCH SỐ =========");
        System.out.println("1. Thêm phần tử");
        System.out.println("2. Sửa phần tử");
        System.out.println("3. Xóa phần tử");
        System.out.println("4. Tìm vị trí của phần tử");
        System.out.println("5. Sắp xếp tăng dần");
        System.out.println("6. Hiển thị danh sách");
        System.out.println("0. Thoát");
        System.out.println("=======================================");
    }

    // 1. Thêm phần tử
    static void them() {
        int giaTri = nhapSoNguyen("Nhập giá trị muốn thêm: ");
        list.add(giaTri);
        System.out.println("Đã thêm " + giaTri + " vào danh sách.");
        hienThi();
    }

    // 2. Sửa phần tử theo vị trí
    static void sua() {
        if (kiemTraRong()) return;
        hienThi();
        int viTri = nhapSoNguyen("Nhập vị trí (index) cần sửa: ");
        if (!viTriHopLe(viTri)) {
            System.out.println("Vị trí không hợp lệ! Phải nằm trong khoảng 0 đến " + (list.size() - 1) + ".");
            return;
        }
        int giaTriMoi = nhapSoNguyen("Nhập giá trị mới: ");
        int giaTriCu = list.set(viTri, giaTriMoi);
        System.out.println("Đã sửa vị trí " + viTri + " từ " + giaTriCu + " thành " + giaTriMoi + ".");
        hienThi();
    }

    // 3. Xóa phần tử theo vị trí
    static void xoa() {
        if (kiemTraRong()) return;
        hienThi();
        int viTri = nhapSoNguyen("Nhập vị trí (index) cần xóa: ");
        if (!viTriHopLe(viTri)) {
            System.out.println("Vị trí không hợp lệ! Phải nằm trong khoảng 0 đến " + (list.size() - 1) + ".");
            return;
        }
        int giaTriXoa = list.remove(viTri);
        System.out.println("Đã xóa giá trị " + giaTriXoa + " tại vị trí " + viTri + ".");
        hienThi();
    }

    // 4. Tìm vị trí của một giá trị
    static void tim() {
        if (kiemTraRong()) return;
        int target = nhapSoNguyen("Nhập giá trị cần tìm: ");
        int viTri = list.indexOf(target);
        if (viTri == -1) {
            System.out.println("Không tìm thấy " + target + " trong danh sách.");
        } else {
            System.out.println("Vị trí của " + target + ": " + viTri);
        }
    }

    // 5. Sắp xếp tăng dần
    static void sapXep() {
        if (kiemTraRong()) return;
        Collections.sort(list);
        System.out.println("Đã sắp xếp tăng dần.");
        hienThi();
    }

    // 6. Hiển thị danh sách
    static void hienThi() {
        if (list.isEmpty()) {
            System.out.println("Danh sách hiện đang trống.");
        } else {
            System.out.println("Danh sách hiện tại: " + list);
        }
    }

    // ----- Các hàm tiện ích -----

    // Đọc số nguyên an toàn, lặp lại khi nhập sai
    static int nhapSoNguyen(String thongBao) {
        while (true) {
            System.out.print(thongBao);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Dữ liệu không hợp lệ! Vui lòng nhập một số nguyên.");
            }
        }
    }

    // Kiểm tra danh sách rỗng
    static boolean kiemTraRong() {
        if (list.isEmpty()) {
            System.out.println("Danh sách đang trống, không thể thực hiện thao tác này!");
            return true;
        }
        return false;
    }

    // Kiểm tra vị trí index có hợp lệ không
    static boolean viTriHopLe(int viTri) {
        return viTri >= 0 && viTri < list.size();
    }
}
