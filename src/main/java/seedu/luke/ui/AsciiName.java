package seedu.luke.ui;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class AsciiName {

    private static final Map<Character, String[]> FONT = new HashMap<>();

    static {
        // All glyphs: 7 rows, consistent-ish width
        FONT.put('L', new String[]{
                "| |     ",
                "| |     ",
                "| |     ",
                "| |     ",
                "| |     ",
                "| |____ ",
                "|______|"
        });

        FONT.put('U', new String[]{
                "| |  | |",
                "| |  | |",
                "| |  | |",
                "| |  | |",
                "| |  | |",
                "| |__| |",
                " \\____/ "
        });

        FONT.put('K', new String[]{
                "| | / / ",
                "| |/ /  ",
                "|   /   ",
                "|  <    ",
                "|   \\   ",
                "| |\\ \\  ",
                "|_| \\_\\ "
        });

        FONT.put('E', new String[]{
                "______ ",
                "| |____ ",
                "|  ____|",
                "| |____ ",
                "| |____ ",
                "| |____ ",
                "|______|"
        });

        FONT.put(' ', new String[]{
                "   ",
                "   ",
                "   ",
                "   ",
                "   ",
                "   ",
                "   "
        });
    }

    public static void printBigName(String name) {
        String upper = name.toUpperCase(Locale.ROOT);

        int H = 7; // must match glyph height

        for (int row = 0; row < H; row++) {
            StringBuilder line = new StringBuilder();

            for (int i = 0; i < upper.length(); i++) {
                char ch = upper.charAt(i);

                String[] glyph = FONT.get(ch);
                if (glyph == null) {
                    glyph = new String[]{
                            "?????? ",
                            "?????? ",
                            "?????? ",
                            "?????? ",
                            "?????? ",
                            "?????? ",
                            "?????? "
                    };
                }

                line.append(glyph[row]).append("  "); // spacing between letters
            }

            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        printBigName("Luke");
    }
}
