package week_01;

public class RailFenceCipher {

    public static String encrypt(String text, int rails) {
        return process(text, rails, true);
    }

    public static String decrypt(String text, int rails) {
        return process(text, rails, false);
    }

    private static String process(String text, int rails, boolean encrypt) {
        if (rails < 2 || rails > 1000) {
            throw new IllegalArgumentException("Số hàng phải từ 2 đến 1000.");
        }

        int[] chars = text.codePoints().toArray();
        int n = chars.length;

        if (rails >= n) return text;

        int[] result = new int[n];
        int index = 0;
        int cycle = 2 * (rails - 1);

        for (int r = 0; r < rails; r++) {
            for (int i = 0; i < n; i++) {
                int row = i % cycle;
                row = Math.min(row, cycle - row);

                if (row == r) {
                    if (encrypt) {
                        result[index++] = chars[i];
                    } else {
                        result[i] = chars[index++];
                    }
                }
            }
        }

        return new String(result, 0, n);
    }
}