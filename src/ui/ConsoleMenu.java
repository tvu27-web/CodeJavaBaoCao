package ui;

import model.Contact;
import service.ContactManager;
import util.Validator;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final ContactManager manager;
    private final Scanner scanner;

    public ConsoleMenu(ContactManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    }

    public void start() {
        int choice = -1;
        do {
            showMainMenu();
            choice = readMenuChoice(1, 5);
            switch (choice) {
                case 1 -> handleAdd();
                case 2 -> handleEditOrDelete();
                case 3 -> handleSearch();
                case 4 -> handleDisplaySorted();
                case 5 -> {
                    System.out.println("\nĐang lưu dữ liệu và đóng ứng dụng...");
                    manager.saveData();
                    System.out.println("Cảm ơn bạn đã sử dụng Ứng dụng Sổ Danh Bạ. Tạm biệt!");
                }
            }
        } while (choice != 5);
        scanner.close();
    }

    private void showMainMenu() {
        System.out.println("\n================ ỨNG DỤNG SỔ DANH BẠ ================");
        System.out.println("  1. Thêm liên hệ mới");
        System.out.println("  2. Sửa / Xóa liên hệ");
        System.out.println("  3. Tìm kiếm liên hệ");
        System.out.println("  4. Hiển thị toàn bộ danh bạ (sắp xếp A-Z)");
        System.out.println("  5. Lưu dữ liệu & Thoát chương trình");
        System.out.println("=====================================================");
        System.out.print("Chọn chức năng (1-5): ");
    }

    private int readMenuChoice(int min, int max) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int num = Integer.parseInt(input);
                if (num >= min && num <= max) {
                    return num;
                }
                System.out.print("Lựa chọn không hợp lệ! Vui lòng nhập số từ " + min + " đến " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Sai định dạng! Vui lòng chỉ nhập chữ số (" + min + "-" + max + "): ");
            }
        }
    }

    // Chức năng 1: Thêm liên hệ mới
    private void handleAdd() {
        System.out.println("\n--- THÊM LIÊN HỆ MỚI ---");

        String name;
        while (true) {
            System.out.print("Nhập họ và tên (*): ");
            name = scanner.nextLine();
            if (Validator.isValidName(name)) {
                break;
            }
            System.out.println("Lỗi: Họ tên không được để trống!");
        }

        String phone;
        while (true) {
            System.out.print("Nhập số điện thoại (10 số, bắt đầu bằng 0) (*): ");
            phone = scanner.nextLine().trim();
            if (!Validator.isValidPhone(phone)) {
                System.out.println("Lỗi: Số điện thoại phải gồm đúng 10 chữ số và bắt đầu bằng số 0!");
            } else if (manager.isPhoneExists(phone)) {
                System.out.println("Lỗi: Số điện thoại này đã tồn tại trong danh bạ!");
            } else {
                break;
            }
        }

        String email;
        while (true) {
            System.out.print("Nhập email (Enter để bỏ qua): ");
            email = scanner.nextLine().trim();
            if (Validator.isValidEmail(email)) {
                break;
            }
            System.out.println("Lỗi: Email không đúng định dạng (ví dụ: ten@gmail.com)!");
        }

        System.out.print("Nhập địa chỉ (Enter để bỏ qua): ");
        String address = scanner.nextLine().trim();

        Contact newContact = new Contact(name, phone, email, address);
        if (manager.addContact(newContact)) {
            System.out.println(">> Thêm liên hệ thành công!");
        } else {
            System.out.println(">> Không thể thêm liên hệ!");
        }
    }

    // Chức năng 2: Sửa / Xóa liên hệ
    private void handleEditOrDelete() {
        if (manager.getTotalContacts() == 0) {
            System.out.println("\n>> Danh bạ hiện đang trống!");
            return;
        }

        System.out.println("\n--- SỬA / XÓA LIÊN HỆ ---");
        System.out.println("  1. Sửa thông tin liên hệ");
        System.out.println("  2. Xóa liên hệ");
        System.out.println("  0. Quay lại Menu chính");
        System.out.print("Chọn thao tác (0-2): ");
        int subChoice = readMenuChoice(0, 2);

        if (subChoice == 1) {
            handleUpdate();
        } else if (subChoice == 2) {
            handleDelete();
        }
    }

    private void handleUpdate() {
        System.out.print("Nhập số điện thoại của liên hệ cần sửa: ");
        String oldPhone = scanner.nextLine().trim();
        Contact existing = manager.searchByPhone(oldPhone);

        if (existing == null) {
            System.out.println(">> Không tìm thấy liên hệ có số điện thoại: " + oldPhone);
            return;
        }

        System.out.println("Thông tin hiện tại: " + existing);
        System.out.println("(Nhấn Enter nếu muốn giữ nguyên thông tin cũ)");

        System.out.print("Họ và tên mới [" + existing.getFullName() + "]: ");
        String newName = scanner.nextLine().trim();
        if (newName.isEmpty()) {
            newName = existing.getFullName();
        }

        String newPhone;
        while (true) {
            System.out.print("Số điện thoại mới [" + existing.getPhoneNumber() + "]: ");
            newPhone = scanner.nextLine().trim();
            if (newPhone.isEmpty()) {
                newPhone = existing.getPhoneNumber();
                break;
            }
            if (!Validator.isValidPhone(newPhone)) {
                System.out.println("Lỗi: SĐT phải gồm 10 chữ số và bắt đầu bằng số 0!");
            } else if (!newPhone.equals(existing.getPhoneNumber()) && manager.isPhoneExists(newPhone)) {
                System.out.println("Lỗi: SĐT mới đã tồn tại ở một liên hệ khác!");
            } else {
                break;
            }
        }

        String newEmail;
        while (true) {
            System.out.print("Email mới [" + existing.getEmail() + "]: ");
            newEmail = scanner.nextLine().trim();
            if (newEmail.isEmpty()) {
                newEmail = existing.getEmail();
                break;
            }
            if (Validator.isValidEmail(newEmail)) {
                break;
            }
            System.out.println("Lỗi: Email không đúng định dạng!");
        }

        System.out.print("Địa chỉ mới [" + existing.getAddress() + "]: ");
        String newAddress = scanner.nextLine().trim();
        if (newAddress.isEmpty()) {
            newAddress = existing.getAddress();
        }

        Contact updated = new Contact(newName, newPhone, newEmail, newAddress);
        if (manager.updateContact(oldPhone, updated)) {
            System.out.println(">> Cập nhật thông tin liên hệ thành công!");
        } else {
            System.out.println(">> Cập nhật thất bại!");
        }
    }

    private void handleDelete() {
        System.out.print("Nhập số điện thoại của liên hệ cần xóa: ");
        String phone = scanner.nextLine().trim();
        Contact existing = manager.searchByPhone(phone);

        if (existing == null) {
            System.out.println(">> Không tìm thấy liên hệ có số điện thoại: " + phone);
            return;
        }

        System.out.println("Liên hệ tìm thấy: " + existing);
        System.out.print("Bạn có chắc chắn muốn xóa liên hệ này? (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {
            if (manager.deleteContact(phone)) {
                System.out.println(">> Đã xóa liên hệ thành công!");
            }
        } else {
            System.out.println(">> Đã hủy thao tác xóa.");
        }
    }

    // Chức năng 3: Tìm kiếm liên hệ
    private void handleSearch() {
        if (manager.getTotalContacts() == 0) {
            System.out.println("\n>> Danh bạ hiện đang trống!");
            return;
        }

        System.out.println("\n--- TÌM KIẾM LIÊN HỆ ---");
        System.out.println("  1. Tìm kiếm theo họ tên");
        System.out.println("  2. Tìm kiếm theo số điện thoại");
        System.out.println("  0. Quay lại Menu chính");
        System.out.print("Chọn cách tìm (0-2): ");
        int subChoice = readMenuChoice(0, 2);

        if (subChoice == 1) {
            System.out.print("Nhập họ tên (hoặc một phần tên) cần tìm: ");
            String keyword = scanner.nextLine();
            List<Contact> results = manager.searchByName(keyword);
            if (results.isEmpty()) {
                System.out.println(">> Không tìm thấy liên hệ phù hợp với từ khóa \"" + keyword + "\".");
            } else {
                System.out.println("\n>> Tìm thấy " + results.size() + " liên hệ phù hợp:");
                printContactTable(results);
            }
        } else if (subChoice == 2) {
            System.out.print("Nhập số điện thoại cần tìm: ");
            String phone = scanner.nextLine().trim();
            Contact found = manager.searchByPhone(phone);
            if (found == null) {
                System.out.println(">> Không tìm thấy liên hệ phù hợp với SĐT: " + phone);
            } else {
                System.out.println("\n>> Kết quả tìm kiếm:");
                printContactTable(List.of(found));
            }
        }
    }

    // Chức năng 4: Hiển thị danh bạ (sắp xếp A-Z)
    private void handleDisplaySorted() {
        List<Contact> sortedList = manager.getAllContactsSorted();
        if (sortedList.isEmpty()) {
            System.out.println("\n>> Danh bạ hiện đang trống!");
            return;
        }
        System.out.println("\n--- DANH SÁCH DANH BẠ (SẮP XẾP A-Z) ---");
        printContactTable(sortedList);
    }

    private void printContactTable(List<Contact> list) {
        String border = "+-----+------------------------+---------------+---------------------------+----------------------+";
        System.out.println(border);
        System.out.printf("| %-3s | %-22s | %-13s | %-25s | %-20s |%n",
                "STT", "Họ và tên", "Số điện thoại", "Email", "Địa chỉ");
        System.out.println(border);

        int stt = 1;
        for (Contact c : list) {
            System.out.printf("| %-3d | %-22s | %-13s | %-25s | %-20s |%n",
                    stt++,
                    truncate(c.getFullName(), 22),
                    c.getPhoneNumber(),
                    truncate(c.getEmail().isEmpty() ? "-" : c.getEmail(), 25),
                    truncate(c.getAddress().isEmpty() ? "-" : c.getAddress(), 20));
        }
        System.out.println(border);
        System.out.println("Tổng số liên hệ: " + list.size());
    }

    private String truncate(String text, int maxLen) {
        if (text.length() <= maxLen) {
            return text;
        }
        return text.substring(0, maxLen - 3) + "...";
    }
}