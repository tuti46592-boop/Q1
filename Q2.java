import java.util.*;

public class PlayfairCipherCA03 {
    static char[][] keyMatrix = new char[5][5];

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== Playfair Cipher ===");
        System.out.print("Enter keyword: ");
        String keyword = input.nextLine().toUpperCase().replace('J', 'I');
        System.out.print("Enter plaintext: ");
        String plaintext = input.nextLine().toUpperCase().replace('J', 'I');

        generateKeyMatrix(keyword);
        displayKeyMatrix();

        String prepared = prepareText(plaintext);
        System.out.print("Prepared Text: ");
        for (int i = 0; i < prepared.length(); i += 2)
            System.out.print(prepared.substring(i, i + 2) + " ");
        System.out.println();

        String encrypted = encrypt(prepared);
        System.out.println("Encrypted Text: " + encrypted);

        String decrypted = cleanDecryptedText(decrypt(encrypted));
        System.out.println("Decrypted Text: " + decrypted);
        input.close();
    }

    static void generateKeyMatrix(String keyword) {
        Set<Character> keySet = new LinkedHashSet<>();
        for (char c : keyword.replaceAll("[^A-Z]", "").toCharArray())
            keySet.add(c);
        for (char c = 'A'; c <= 'Z'; c++)
            if (c != 'J') keySet.add(c);

        Iterator<Character> it = keySet.iterator();
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                keyMatrix[i][j] = it.next();
    }

    static void displayKeyMatrix() {
        System.out.println("Key Matrix:");
        for (char[] row : keyMatrix) {
            for (char c : row) System.out.print(c + " ");
            System.out.println();
        }
    }

    static String prepareText(String text) {
        text = text.replaceAll("[^A-Z]", "");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); ) {
            char a = text.charAt(i++);
            char b = (i < text.length()) ? text.charAt(i) : 'X';
            if (a == b) sb.append(a).append('X');
            else {
                sb.append(a).append(b);
                i++;
            }
        }
        if (sb.length() % 2 != 0) sb.append('X');
        return sb.toString();
    }

    static int[] findPosition(char c) {
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                if (keyMatrix[i][j] == c) return new int[]{i, j};
        return null;
    }

    static String encrypt(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i), b = text.charAt(i + 1);
            int[] p1 = findPosition(a), p2 = findPosition(b);
            if (p1[0] == p2[0]) {
                sb.append(keyMatrix[p1[0]][(p1[1] + 1) % 5]);
                sb.append(keyMatrix[p2[0]][(p2[1] + 1) % 5]);
            } else if (p1[1] == p2[1]) {
                sb.append(keyMatrix[(p1[0] + 1) % 5][p1[1]]);
                sb.append(keyMatrix[(p2[0] + 1) % 5][p2[1]]);
            } else {
                sb.append(keyMatrix[p1[0]][p2[1]]);
                sb.append(keyMatrix[p2[0]][p1[1]]);
            }
        }
        return sb.toString();
    }

    static String decrypt(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i), b = text.charAt(i + 1);
            int[] p1 = findPosition(a), p2 = findPosition(b);
            if (p1[0] == p2[0]) {
                sb.append(keyMatrix[p1[0]][(p1[1] + 4) % 5]);
                sb.append(keyMatrix[p2[0]][(p2[1] + 4) % 5]);
            } else if (p1[1] == p2[1]) {
                sb.append(keyMatrix[(p1[0] + 4) % 5][p1[1]]);
                sb.append(keyMatrix[(p2[0] + 4) % 5][p2[1]]);
            } else {
                sb.append(keyMatrix[p1[0]][p2[1]]);
                sb.append(keyMatrix[p2[0]][p1[1]]);
            }
        }
        return sb.toString();
    }

    static String cleanDecryptedText(String text) {
        return text.replaceAll("X", "");
    }
}
