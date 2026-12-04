package util;

public class Validator {
    private static final String PHONE_REGEX = "^0\\d{9}$";
    private static final String EMAIL_REGEX = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.trim().matches(PHONE_REGEX);
    }

    public static boolean isValidEmail(String email) {
        // Email là trường tùy chọn (BR-04): cho phép bỏ trống, nhưng nếu nhập phải đúng định dạng
        if (email == null || email.trim().isEmpty()) {
            return true;
        }
        return email.trim().matches(EMAIL_REGEX);
    }
}