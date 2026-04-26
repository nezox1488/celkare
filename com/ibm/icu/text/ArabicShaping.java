package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/ArabicShaping.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ArabicShaping {

    // ========== ПОЛЯ ==========
    private final int options;
    private boolean isLogical;
    private boolean spacesRelativeToTextBeginEnd;
    private char tailChar;
    public static final int SEEN_TWOCELL_NEAR = 2097152;
    public static final int SEEN_MASK = 7340032;
    public static final int YEHHAMZA_TWOCELL_NEAR = 16777216;
    public static final int YEHHAMZA_MASK = 58720256;
    public static final int TASHKEEL_BEGIN = 262144;
    public static final int TASHKEEL_END = 393216;
    public static final int TASHKEEL_RESIZE = 524288;
    public static final int TASHKEEL_REPLACE_BY_TATWEEL = 786432;
    public static final int TASHKEEL_MASK = 917504;
    public static final int SPACES_RELATIVE_TO_TEXT_BEGIN_END = 67108864;
    public static final int SPACES_RELATIVE_TO_TEXT_MASK = 67108864;
    public static final int SHAPE_TAIL_NEW_UNICODE = 134217728;
    public static final int SHAPE_TAIL_TYPE_MASK = 134217728;
    public static final int LENGTH_GROW_SHRINK = 0;
    public static final int LAMALEF_RESIZE = 0;
    public static final int LENGTH_FIXED_SPACES_NEAR = 1;
    public static final int LAMALEF_NEAR = 1;
    public static final int LENGTH_FIXED_SPACES_AT_END = 2;
    public static final int LAMALEF_END = 2;
    public static final int LENGTH_FIXED_SPACES_AT_BEGINNING = 3;
    public static final int LAMALEF_BEGIN = 3;
    public static final int LAMALEF_AUTO = 65536;
    public static final int LENGTH_MASK = 65539;
    public static final int LAMALEF_MASK = 65539;
    public static final int TEXT_DIRECTION_LOGICAL = 0;
    public static final int TEXT_DIRECTION_VISUAL_RTL = 0;
    public static final int TEXT_DIRECTION_VISUAL_LTR = 4;
    public static final int TEXT_DIRECTION_MASK = 4;
    public static final int LETTERS_NOOP = 0;
    public static final int LETTERS_SHAPE = 8;
    public static final int LETTERS_UNSHAPE = 16;
    public static final int LETTERS_SHAPE_TASHKEEL_ISOLATED = 24;
    public static final int LETTERS_MASK = 24;
    public static final int DIGITS_NOOP = 0;
    public static final int DIGITS_EN2AN = 32;
    public static final int DIGITS_AN2EN = 64;
    public static final int DIGITS_EN2AN_INIT_LR = 96;
    public static final int DIGITS_EN2AN_INIT_AL = 128;
    public static final int DIGITS_MASK = 224;
    public static final int DIGIT_TYPE_AN = 0;
    public static final int DIGIT_TYPE_AN_EXTENDED = 256;
    public static final int DIGIT_TYPE_MASK = 256;
    private static final char HAMZAFE_CHAR = 65152;
    private static final char HAMZA06_CHAR = 1569;
    private static final char YEH_HAMZA_CHAR = 1574;
    private static final char YEH_HAMZAFE_CHAR = 65161;
    private static final char LAMALEF_SPACE_SUB = 65535;
    private static final char TASHKEEL_SPACE_SUB = 65534;
    private static final char LAM_CHAR = 1604;
    private static final char SPACE_CHAR = 32;
    private static final char SHADDA_CHAR = 65148;
    private static final char SHADDA06_CHAR = 1617;
    private static final char TATWEEL_CHAR = 1600;
    private static final char SHADDA_TATWEEL_CHAR = 65149;
    private static final char NEW_TAIL_CHAR = 65139;
    private static final char OLD_TAIL_CHAR = 8203;
    private static final int SHAPE_MODE = 0;
    private static final int DESHAPE_MODE = 1;
    private static final int IRRELEVANT = 4;
    private static final int LAMTYPE = 16;
    private static final int ALEFTYPE = 32;
    private static final int LINKR = 1;
    private static final int LINKL = 2;
    private static final int LINK_MASK = 3;
    private static final int[] irrelevantPos;
    private static final int[] tailFamilyIsolatedFinal;
    private static final int[] tashkeelMedial;
    private static final char[] yehHamzaToYeh;
    private static final char[] convertNormalizedLamAlef;
    private static final int[] araLink;
    private static final int[] presLink;
    private static int[] convertFEto06;
    private static final int[][][] shapeTable;

    // ========== МЕТОДЫ ==========

    public int shape(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, int arg5) throws com.ibm.icu.text.ArabicShapingException {
        // Байткод инструкций: 187
        // Строковые константы: "source can not be null", "bad source start (", ") or length (" и еще 8
        // Числовые константы: 917504, 917504, 262144, 917504, 393216 и еще 12
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.text.ArabicShaping.internalShape и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void shape(char[] arg0, int arg1, int arg2) throws com.ibm.icu.text.ArabicShapingException {
        // Байткод инструкций: 21
        // Строковые константы: "Cannot shape in place with len..."
        // Числовые константы: 65539
        // Вызовы методов: com.ibm.icu.text.ArabicShapingException.<init>, com.ibm.icu.text.ArabicShaping.shape
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String shape(java.lang.String arg0) throws com.ibm.icu.text.ArabicShapingException {
        // Байткод инструкций: 41
        // Числовые константы: 65539
        // Вызовы методов: java.lang.String.toCharArray, com.ibm.icu.text.ArabicShaping.shape, java.lang.String.<init>
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ArabicShaping(int arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "bad DIGITS options"
        // Числовые константы: 67108864, 67108864, 134217728, 134217728, 65139
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options, com.ibm.icu.text.ArabicShaping.isLogical, com.ibm.icu.text.ArabicShaping.spacesRelativeToTextBeginEnd, com.ibm.icu.text.ArabicShaping.tailChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.getClass
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 201
        // Строковые константы: "LamAlef resize", "LamAlef spaces at near", "LamAlef spaces at begin" и еще 22
        // Числовые константы: 65539, 7340032, 58720256, 917504
        // Вызовы методов: java.lang.Object.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shapeToArabicDigitsWithContext(char[] arg0, int arg1, int arg2, char arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.impl.UBiDiProps.getClass
        // Доступ к полям: com.ibm.icu.impl.UBiDiProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void invertBuffer(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static char changeLamAlef(char arg0) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private static int specialChar(char arg0) {
        // Байткод инструкций: 62
        // Числовые константы: 65136, 65151
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getLink(char arg0) {
        // Байткод инструкций: 43
        // Числовые константы: 65136, 65276, 65136
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.araLink, com.ibm.icu.text.ArabicShaping.presLink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int countSpacesLeft(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int countSpacesRight(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isTashkeelChar(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int isSeenTailFamilyChar(char arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 65201, 65215, 65201
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.tailFamilyIsolatedFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int isSeenFamilyChar(char arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isTailChar(char arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 65139
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAlefMaksouraChar(char arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 65263, 65264
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isYehHamzaChar(char arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 65161, 65162
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isTashkeelCharFE(char arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 65141, 65136, 65151
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int isTashkeelOnTatweelChar(char arg0) {
        // Байткод инструкций: 38
        // Числовые константы: 65136, 65151, 65139, 65141, 65149 и еще 4
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.tashkeelMedial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int isIsolatedTashkeelChar(char arg0) {
        // Байткод инструкций: 32
        // Числовые константы: 65136, 65151, 65139, 65141, 65136 и еще 2
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.tashkeelMedial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isAlefChar(char arg0) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isLamAlefChar(char arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 65269, 65276
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isNormalizedLamAlefChar(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int calculateSize(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 111
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.isAlefChar, com.ibm.icu.text.ArabicShaping.isTashkeelCharFE, com.ibm.icu.text.ArabicShaping.isLamAlefChar и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options, com.ibm.icu.text.ArabicShaping.isLogical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int countSpaceSub(char[] arg0, int arg1, char arg2) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void shiftArray(char[] arg0, int arg1, int arg2, char arg3) {
        // Байткод инструкций: 28
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int flipArray(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int handleTashkeelWithTatweel(char[] arg0, int arg1) {
        // Байткод инструкций: 51
        // Числовые константы: 65149, 65148
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.isTashkeelOnTatweelChar, com.ibm.icu.text.ArabicShaping.isIsolatedTashkeelChar и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleGeneratedSpaces(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 286
        // Числовые константы: 65539, 917504, 393216, 262144, 65535 и еще 16
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.countSpaceSub, com.ibm.icu.text.ArabicShaping.shiftArray, com.ibm.icu.text.ArabicShaping.flipArray и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options, com.ibm.icu.text.ArabicShaping.isLogical, com.ibm.icu.text.ArabicShaping.spacesRelativeToTextBeginEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean expandCompositCharAtBegin(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.countSpacesRight, com.ibm.icu.text.ArabicShaping.isNormalizedLamAlefChar и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.convertNormalizedLamAlef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean expandCompositCharAtEnd(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.countSpacesLeft, com.ibm.icu.text.ArabicShaping.isNormalizedLamAlefChar и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.convertNormalizedLamAlef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean expandCompositCharAtNear(char[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 133
        // Числовые константы: 65161, 65152
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.isNormalizedLamAlefChar, com.ibm.icu.text.ArabicShaping.isSeenTailFamilyChar, com.ibm.icu.text.ArabicShaping.isYehHamzaChar и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.convertNormalizedLamAlef, com.ibm.icu.text.ArabicShaping.tailChar, com.ibm.icu.text.ArabicShaping.yehHamzaToYeh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int expandCompositChar(char[] arg0, int arg1, int arg2, int arg3, int arg4) throws com.ibm.icu.text.ArabicShapingException {
        // Байткод инструкций: 267
        // Строковые константы: "No spacefor lamalef", "No spacefor lamalef", "No spacefor lamalef" и еще 4
        // Числовые константы: 65539, 7340032, 58720256, 65536, 2097152 и еще 1
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.expandCompositCharAtEnd, com.ibm.icu.text.ArabicShaping.expandCompositCharAtBegin, com.ibm.icu.text.ArabicShaping.expandCompositCharAtNear, com.ibm.icu.text.ArabicShapingException.<init>, com.ibm.icu.text.ArabicShaping.isNormalizedLamAlefChar и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options, com.ibm.icu.text.ArabicShaping.isLogical, com.ibm.icu.text.ArabicShaping.spacesRelativeToTextBeginEnd, com.ibm.icu.text.ArabicShaping.convertNormalizedLamAlef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int normalize(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 42
        // Числовые константы: 65136, 65276, 65136
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.isLamAlefChar
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.convertFEto06
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int deshapeNormalize(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 129
        // Числовые константы: 58720256, 16777216, 7340032, 2097152, 65152 и еще 3
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.isAlefMaksouraChar, com.ibm.icu.text.ArabicShaping.isTailChar, com.ibm.icu.text.ArabicShaping.isSeenTailFamilyChar, com.ibm.icu.text.ArabicShaping.isLamAlefChar и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options, com.ibm.icu.text.ArabicShaping.convertFEto06
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int shapeUnicode(char[] arg0, int arg1, int arg2, int arg3, int arg4) throws com.ibm.icu.text.ArabicShapingException {
        // Байткод инструкций: 356
        // Числовые константы: 65280, 2147483647, 65535, 65534, 65136 и еще 1
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.normalize, com.ibm.icu.text.ArabicShaping.getLink, com.ibm.icu.text.ArabicShaping.isTashkeelChar, com.ibm.icu.text.ArabicShaping.changeLamAlef, com.ibm.icu.text.ArabicShaping.isSeenFamilyChar и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.shapeTable, com.ibm.icu.text.ArabicShaping.irrelevantPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int deShapeUnicode(char[] arg0, int arg1, int arg2, int arg3) throws com.ibm.icu.text.ArabicShapingException {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.deshapeNormalize, com.ibm.icu.text.ArabicShaping.expandCompositChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int internalShape(char[] arg0, int arg1, int arg2, char[] arg3, int arg4, int arg5) throws com.ibm.icu.text.ArabicShapingException {
        // Байткод инструкций: 257
        // Строковые константы: "not enough room for result dat..."
        // Числовые константы: 65539, 917504, 917504, 786432, 917504 и еще 1
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.calculateSize, java.lang.System.arraycopy, com.ibm.icu.text.ArabicShaping.invertBuffer, com.ibm.icu.text.ArabicShaping.shapeUnicode, com.ibm.icu.text.ArabicShaping.handleTashkeelWithTatweel и другие...
        // Доступ к полям: com.ibm.icu.text.ArabicShaping.options, com.ibm.icu.text.ArabicShaping.isLogical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
