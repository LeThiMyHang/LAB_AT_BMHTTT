package week_01;

public class TranspositionCipher {

    public static String encrypt(String text, int key) {
        checkKey(key);
        StringBuilder result = new StringBuilder();

        for (int col = 0; col < key; col++) {
            for (int i = col; i < text.length(); i += key) {
                result.append(text.charAt(i));
            }
        }

        return result.toString();
    }

    public static String decrypt(String text, int key) {
        checkKey(key);
        char[] result = new char[text.length()];
        int index = 0;

        for (int col = 0; col < key; col++) {
            for (int i = col; i < text.length(); i += key) {
                result[i] = text.charAt(index++);
            }
        }

        return new String(result);
    }

    private static void checkKey(int key) {
        if (key < 2 || key > 1000) {
            throw new IllegalArgumentException(
                    "Khóa phải từ 2 đến 1000.");
        }
    }
}