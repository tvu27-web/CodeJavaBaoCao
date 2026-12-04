package storage;

import model.Contact;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class FileStorage {
    private final String filePath;

    public FileStorage(String filePath) {
        this.filePath = filePath;
    }

    public boolean saveContacts(ArrayList<Contact> list) {
        File file = new File(filePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(list);
            System.out.println("[Hệ thống] Đã lưu " + list.size() + " liên hệ vào tệp " + filePath);
            return true;
        } catch (IOException e) {
            System.out.println("[Lỗi I/O] Không thể ghi dữ liệu vào tệp: " + e.getMessage());
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public ArrayList<Contact> loadContacts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Object data = ois.readObject();
            if (data instanceof ArrayList<?>) {
                ArrayList<Contact> loaded = (ArrayList<Contact>) data;
                System.out.println("[Hệ thống] Đã tải thành công " + loaded.size() + " liên hệ từ tệp " + filePath);
                return loaded;
            }
        } catch (FileNotFoundException e) {
            System.out.println("[Hệ thống] Chưa có tệp dữ liệu (" + filePath + "). Khởi tạo danh bạ mới.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("[Lỗi đọc tệp] Dữ liệu tệp bị hỏng hoặc không tương thích: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}