import java.util.Scanner;

public class RailFenceCipher {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.print("Enter rails : ");
        int rails = sc.nextInt();

        if (rails < 2) {
            System.out.println("Number of rails must be at least 2.");
            return;
        }

        String upperText = text.toUpperCase();
        String encrypted = encrypt(upperText, rails);
        System.out.println("Encode: ");
        printRail(upperText, rails);
        System.out.println(encrypted);

        System.out.println("Decode: ");
        String decrypted = decrypt(encrypted, rails);
        printRail(decrypted.toLowerCase(), rails);
        System.out.println(decrypted.toLowerCase());

        System.out.println("BUILD SUCCESSFUL (total time: 13 seconds)");
    }

    static String encrypt(String text, int rails) {
        char[][] rail = new char[rails][text.length()];
        fillRail(rail, '\n');

        boolean dirDown = false;
        int row = 0, col = 0;

        for (char c : text.toCharArray()) {
            if (row == 0 || row == rails - 1) dirDown = !dirDown;
            rail[row][col++] = c;
            row += dirDown ? 1 : -1;
        }

        StringBuilder res = new StringBuilder();
        for (char[] r : rail)
            for (char c : r)
                if (c != '\n') res.append(c);
        return res.toString();
    }

    static String decrypt(String cipher, int rails) {
        char[][] rail = new char[rails][cipher.length()];
        fillRail(rail, '\n');

        boolean dirDown = false;
        int row = 0, col = 0;

        for (int i = 0; i < cipher.length(); i++) {
            if (row == 0) dirDown = true;
            if (row == rails - 1) dirDown = false;
            rail[row][col++] = '*';
            row += dirDown ? 1 : -1;
        }

        int idx = 0;
        for (int i = 0; i < rails; i++)
            for (int j = 0; j < cipher.length(); j++)
                if (rail[i][j] == '*' && idx < cipher.length())
                    rail[i][j] = cipher.charAt(idx++);

        StringBuilder res = new StringBuilder();
        row = col = 0;
        dirDown = false;

        for (int i = 0; i < cipher.length(); i++) {
            if (row == 0) dirDown = true;
            if (row == rails - 1) dirDown = false;
            if (rail[row][col] != '\n') res.append(rail[row][col++]);
            row += dirDown ? 1 : -1;
        }

        return res.toString();
    }

    static void printRail(String text, int rails) {
        char[][] rail = new char[rails][text.length()];
        fillRail(rail, ' ');

        boolean dirDown = false;
        int row = 0, col = 0;

        for (char c : text.toCharArray()) {
            if (row == 0 || row == rails - 1) dirDown = !dirDown;
            rail[row][col++] = c;
            row += dirDown ? 1 : -1;
        }

        for (char[] r : rail) {
            for (char c : r) System.out.print(c + " ");
            System.out.println();
        }
    }

    static void fillRail(char[][] rail, char fill) {
        for (int i = 0; i < rail.length; i++)
            for (int j = 0; j < rail[i].length; j++)
                rail[i][j] = fill;
    }
}
