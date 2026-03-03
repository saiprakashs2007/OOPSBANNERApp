public class OOPSBannerAppUC7 {

    
    static class CharacterPatternMap {
        private char character;
        private String[] pattern;

        
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

       
        public String[] getPattern() {
            return pattern;
        }
    }

    
    static CharacterPatternMap getCharacterPattern(char ch) {
        CharacterPatternMap[] patterns = {
                new CharacterPatternMap('O', new String[]{
                        "  *****   ",
                        " *     *  ",
                        " *     *  ",
                        " *     *  ",
                        " *     *  ",
                        " *     *  ",
                        "  *****   "
                }),
                new CharacterPatternMap('P', new String[]{
                        "  *****   ",
                        " *     *  ",
                        " *     *  ",
                        " *****   ",
                        " *       ",
                        " *       ",
                        " *       "
                }),
                new CharacterPatternMap('S', new String[]{
                        " ******  ",
                        " *       ",
                        " *       ",
                        " *****   ",
                        "       * ",
                        "       * ",
                        " ******  "
                })
        };

        for (CharacterPatternMap cpm : patterns) {
            if (cpm.getCharacter() == ch) {
                return cpm;
            }
        }
        return null;
    }

    public static void main(String[] args) {

        char[] word = {'O', 'O', 'P', 'S'};

        
        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word) {
                CharacterPatternMap patternMap = getCharacterPattern(ch);
                line.append(patternMap.getPattern()[row]).append(" ");
            }

            System.out.println(line.toString());
        }
    }
}