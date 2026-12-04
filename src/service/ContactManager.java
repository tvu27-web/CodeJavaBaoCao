package service;

import model.Contact;
import storage.FileStorage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ContactManager {
    private ArrayList<Contact> contacts;
    private final FileStorage fileStorage;

    public ContactManager(String filePath) {
        this.fileStorage = new FileStorage(filePath);
        this.contacts = new ArrayList<>();
    }

    public void loadData() {
        this.contacts = fileStorage.loadContacts();
    }

    public boolean saveData() {
        return fileStorage.saveContacts(contacts);
    }

    public boolean isPhoneExists(String phoneNumber) {
        if (phoneNumber == null) {
            return false;
        }
        String target = phoneNumber.trim();
        for (Contact c : contacts) {
            if (c.getPhoneNumber().equals(target)) {
                return true;
            }
        }
        return false;
    }

    public boolean addContact(Contact contact) {
        if (contact == null || isPhoneExists(contact.getPhoneNumber())) {
            return false;
        }
        contacts.add(contact);
        return true;
    }

    public Contact searchByPhone(String phoneNumber) {
        if (phoneNumber == null) {
            return null;
        }
        String target = phoneNumber.trim();
        for (Contact c : contacts) {
            if (c.getPhoneNumber().equals(target)) {
                return c;
            }
        }
        return null;
    }

    public List<Contact> searchByName(String keyword) {
        List<Contact> results = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }
        String key = keyword.trim().toLowerCase();
        for (Contact c : contacts) {
            if (c.getFullName().toLowerCase().contains(key)) {
                results.add(c);
            }
        }
        Collections.sort(results);
        return results;
    }

    public boolean updateContact(String oldPhone, Contact updatedInfo) {
        Contact existing = searchByPhone(oldPhone);
        if (existing == null || updatedInfo == null) {
            return false;
        }
        // Kiểm tra trùng nếu người dùng đổi sang số điện thoại khác
        if (!existing.getPhoneNumber().equals(updatedInfo.getPhoneNumber())
                && isPhoneExists(updatedInfo.getPhoneNumber())) {
            return false;
        }
        existing.setFullName(updatedInfo.getFullName());
        existing.setPhoneNumber(updatedInfo.getPhoneNumber());
        existing.setEmail(updatedInfo.getEmail());
        existing.setAddress(updatedInfo.getAddress());
        return true;
    }

    public boolean deleteContact(String phoneNumber) {
        Contact existing = searchByPhone(phoneNumber);
        if (existing == null) {
            return false;
        }
        return contacts.remove(existing);
    }

    public List<Contact> getAllContactsSorted() {
        Collections.sort(contacts);
        return new ArrayList<>(contacts);
    }

    public int getTotalContacts() {
        return contacts.size();
    }
}