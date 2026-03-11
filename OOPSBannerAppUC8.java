import java.util.HashMap;
import java.util.Map;

/**
 * OOPS Banner App - UC8
 * Uses HashMap to store character patterns and render banner text.
 */
public class OOPSBannerAppUC8 {

    /**
     * Utility method to create and return the map of character patterns
     * @return Map containing character as key and pattern as value
     */
    public static Map<Character, String[]> buildCharacterPatterns() {

        Map<Character, String[]> patternMap = new HashMap<>();

        String[] O = {
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };

        String[] P = {
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        };

        String[] S = {
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        };

        patternMap.put('O', O);
        patternMap.put('P', P);
        patternMap.put('S', S);

        return patternMap;
    }

    /**
     * Method to render banner message
     * @param message word to display
     * @param patterns map containing character patterns
     */
    public static void renderBanner(String message, Map<Character, String[]> patterns) {

        StringBuilder[] bannerLines = new StringBuilder[7];

        for (int i = 0; i < 7; i++) {
            bannerLines[i] = new StringBuilder();
        }

        for (char ch : message.toCharArray()) {

            String[] pattern = patterns.get(ch);

            if (pattern != null) {

                for (int i = 0; i < 7; i++) {
                    bannerLines[i].append(pattern[i]).append("  ");
                }

            }
        }

        for (StringBuilder line : bannerLines) {
            System.out.println(line.toString());
        }
    }

    /**
     * Main method
     */
    public static void main(String[] args) {

        Map<Character, String[]> patterns = buildCharacterPatterns();

        String message = "OOPS";

        renderBanner(message, patterns);
    }
}