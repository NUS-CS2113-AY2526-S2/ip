package seedu.luke.ui;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Utility class that prints large ASCII-art text for introduction page
 * Stores modified character glyphs based on writer's name
 * line-by-line using ASCII font representations.
 */
public class AsciiName {

    private static final Map<Character, String[]> FONT = new HashMap<>();

    static {
        /**
         * Mapping between characters and their ASCII-art glyph representations.
         * Each glyph consists of 7 rows forming a large character.
         */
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

    /**
     * Prints the provided name using ASCII-art characters.
     * Unsupported characters are replaced with placeholder symbols.
     *
     * @param name Name to display in large ASCII format.
     */
    public static void printBigName(String name) {
        String upper = name.toUpperCase(Locale.ROOT);

        int H = 7;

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

                line.append(glyph[row]).append("  ");
            }

            System.out.println(line);
        }
    }

}
