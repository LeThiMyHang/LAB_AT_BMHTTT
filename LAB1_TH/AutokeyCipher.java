package week_01;

public class AutokeyCipher {

    public static String encrypt(String text, String key) {
        return process(text, key, true);
    }

    public static String decrypt(String text, String key) {
        return process(text, key, false);
    }

    private static String process(String text, String key,
                                  boolean encrypt) {

        key = key.toUpperCase(java.util.Locale.ROOT);

        if (!key.matches("[A-Z]+")) {
            throw new IllegalArgumentException(
                    "Khóa Autokey chỉ gồm A-Z.");
        }

        StringBuilder fullKey = new StringBuilder(key);
        StringBuilder result = new StringBuilder();
        int index = 0;

        for (char c : text.toCharArray()) {

            if ((c >= 'A' && c <= 'Z') ||
                (c >= 'a' && c <= 'z')) {

                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int p = c - base;
                int k = fullKey.charAt(index++) - 'A';

                int value = encrypt
                        ? (p + k) % 26
                        : (p - k + 26) % 26;

                result.append((char) (base + value));

                fullKey.append((char)
                        ('A' + (encrypt ? p : value)));

            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}