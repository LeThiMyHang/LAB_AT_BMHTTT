package week_01;

import java.util.Locale;

public class PlayfairCipher {

    private static String alphabet(String key) {
        key = key.trim().toUpperCase(Locale.ROOT);

        if (!key.matches("[A-Z]+")) {
            throw new IllegalArgumentException("Khóa Playfair chỉ gồm A-Z.");
        }

        String data = (key + "ABCDEFGHIJKLMNOPQRSTUVWXYZ")
                .replace('J', 'I');

        StringBuilder result = new StringBuilder();

        for (char c : data.toCharArray()) {
            if (result.indexOf(String.valueOf(c)) == -1) {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static String getKeyMatrix(String key) {
        String a = alphabet(key);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < 25; i++) {
            result.append(a.charAt(i)).append(' ');
            if (i % 5 == 4) result.append('\n');
        }

        return result.toString();
    }

    public static String encrypt(String text, String key) {
        return process(text, key, true);
    }

    public static String decrypt(String text, String key) {
        return process(text, key, false);
    }

    private static String process(String text, String key, boolean encrypt) {
        String a = alphabet(key);

        text = text.toUpperCase(Locale.ROOT)
                .replaceAll("[^A-Z]", "")
                .replace('J', 'I');

        if (text.isEmpty()) {
            throw new IllegalArgumentException("Chưa nhập văn bản A-Z.");
        }

        if (encrypt) {
            StringBuilder pairs = new StringBuilder();
            int i = 0;

            while (i < text.length()) {
                char first = text.charAt(i++);
                pairs.append(first);

                if (i == text.length() || first == text.charAt(i)) {
                    pairs.append(first == 'X' ? 'Q' : 'X');
                } else {
                    pairs.append(text.charAt(i++));
                }
            }

            text = pairs.toString();
        }

        if (text.length() % 2 != 0) {
            throw new IllegalArgumentException("Bản mã phải có độ dài chẵn.");
        }

        StringBuilder result = new StringBuilder();
        int step = encrypt ? 1 : 4;

        for (int i = 0; i < text.length(); i += 2) {
            int p = a.indexOf(text.charAt(i));
            int q = a.indexOf(text.charAt(i + 1));

            int r1 = p / 5, c1 = p % 5;
            int r2 = q / 5, c2 = q % 5;

            if (r1 == r2) {
                c1 = (c1 + step) % 5;
                c2 = (c2 + step) % 5;
            } else if (c1 == c2) {
                r1 = (r1 + step) % 5;
                r2 = (r2 + step) % 5;
            } else {
                int temp = c1;
                c1 = c2;
                c2 = temp;
            }

            result.append(a.charAt(r1 * 5 + c1));
            result.append(a.charAt(r2 * 5 + c2));
        }

        return result.toString();
    }
}