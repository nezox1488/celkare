package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Bidi.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Bidi {

    // ========== ПОЛЯ ==========
    public static final byte LEVEL_DEFAULT_LTR = 126;
    public static final byte LEVEL_DEFAULT_RTL = 127;
    public static final byte MAX_EXPLICIT_LEVEL = 125;
    public static final byte LEVEL_OVERRIDE = -128;
    public static final int MAP_NOWHERE = -1;
    public static final byte LTR = 0;
    public static final byte RTL = 1;
    public static final byte MIXED = 2;
    public static final byte NEUTRAL = 3;
    public static final short KEEP_BASE_COMBINING = 1;
    public static final short DO_MIRRORING = 2;
    public static final short INSERT_LRM_FOR_NUMERIC = 4;
    public static final short REMOVE_BIDI_CONTROLS = 8;
    public static final short OUTPUT_REVERSE = 16;
    public static final short REORDER_DEFAULT = 0;
    public static final short REORDER_NUMBERS_SPECIAL = 1;
    public static final short REORDER_GROUP_NUMBERS_WITH_R = 2;
    public static final short REORDER_RUNS_ONLY = 3;
    public static final short REORDER_INVERSE_NUMBERS_AS_L = 4;
    public static final short REORDER_INVERSE_LIKE_DIRECT = 5;
    public static final short REORDER_INVERSE_FOR_NUMBERS_SPECIAL = 6;
    static final short REORDER_COUNT = 7;
    static final short REORDER_LAST_LOGICAL_TO_VISUAL = 1;
    public static final int OPTION_DEFAULT = 0;
    public static final int OPTION_INSERT_MARKS = 1;
    public static final int OPTION_REMOVE_CONTROLS = 2;
    public static final int OPTION_STREAMING = 4;
    static final byte field65 = 0;
    static final byte field70 = 1;
    static final byte EN = 2;
    static final byte ES = 3;
    static final byte ET = 4;
    static final byte AN = 5;
    static final byte CS = 6;
    static final byte field61 = 7;
    static final byte field71 = 8;
    static final byte WS = 9;
    static final byte ON = 10;
    static final byte LRE = 11;
    static final byte LRO = 12;
    static final byte AL = 13;
    static final byte RLE = 14;
    static final byte RLO = 15;
    static final byte PDF = 16;
    static final byte NSM = 17;
    static final byte BN = 18;
    static final byte FSI = 19;
    static final byte LRI = 20;
    static final byte RLI = 21;
    static final byte PDI = 22;
    static final byte ENL = 23;
    static final byte ENR = 24;
    public static final int CLASS_DEFAULT = 23;
    static final int SIMPLE_PARAS_COUNT = 10;
    static final int SIMPLE_OPENINGS_COUNT = 20;
    private static final char CR = 13;
    private static final char LF = 10;
    static final int LRM_BEFORE = 1;
    static final int LRM_AFTER = 2;
    static final int RLM_BEFORE = 4;
    static final int RLM_AFTER = 8;
    static final byte FOUND_L;
    static final byte FOUND_R;
    static final int ISOLATE = 256;
    com.ibm.icu.text.Bidi paraBidi;
    final com.ibm.icu.impl.UBiDiProps bdp;
    char[] text;
    int originalLength;
    int length;
    int resultLength;
    boolean mayAllocateText;
    boolean mayAllocateRuns;
    byte[] dirPropsMemory;
    byte[] levelsMemory;
    byte[] dirProps;
    byte[] levels;
    boolean isInverse;
    int reorderingMode;
    int reorderingOptions;
    boolean orderParagraphsLTR;
    byte paraLevel;
    byte defaultParaLevel;
    java.lang.String prologue;
    java.lang.String epilogue;
    com.ibm.icu.text.Bidi$ImpTabPair impTabPair;
    byte direction;
    int flags;
    int lastArabicPos;
    int trailingWSStart;
    int paraCount;
    int[] paras_limit;
    byte[] paras_level;
    int runCount;
    com.ibm.icu.text.BidiRun[] runsMemory;
    com.ibm.icu.text.BidiRun[] runs;
    com.ibm.icu.text.BidiRun[] simpleRuns;
    com.ibm.icu.text.Bidi$Isolate[] isolates;
    int isolateCount;
    int[] logicalToVisualRunsMap;
    boolean isGoodLogicalToVisualRunsMap;
    com.ibm.icu.text.BidiClassifier customClassifier;
    com.ibm.icu.text.Bidi$InsertPoints insertPoints;
    int controlCount;
    static final int DirPropFlagMultiRuns;
    static final int[] DirPropFlagLR;
    static final int[] DirPropFlagE;
    static final int[] DirPropFlagO;
    static final int MASK_LTR;
    static final int MASK_RTL;
    static final int MASK_R_AL;
    static final int MASK_STRONG_EN_AN;
    static final int MASK_EXPLICIT;
    static final int MASK_BN_EXPLICIT;
    static final int MASK_ISO;
    static final int MASK_B_S;
    static final int MASK_WS;
    static final int MASK_POSSIBLE_N;
    static final int MASK_EMBEDDING;
    static final int NOT_SEEKING_STRONG = 0;
    static final int SEEKING_STRONG_FOR_PARA = 1;
    static final int SEEKING_STRONG_FOR_FSI = 2;
    static final int LOOKING_FOR_PDI = 3;
    private static final int IMPTABPROPS_COLUMNS = 16;
    private static final int IMPTABPROPS_RES = 15;
    private static final short[] groupProp;
    private static final short field72 = 0;
    private static final short field73 = 1;
    private static final short _EN = 2;
    private static final short _AN = 3;
    private static final short _ON = 4;
    private static final short field74 = 5;
    private static final short field75 = 6;
    private static final short[][] impTabProps;
    private static final int IMPTABLEVELS_COLUMNS = 8;
    private static final int IMPTABLEVELS_RES = 7;
    private static final byte[][] impTabL_DEFAULT;
    private static final byte[][] impTabR_DEFAULT;
    private static final short[] impAct0;
    private static final com.ibm.icu.text.Bidi$ImpTabPair impTab_DEFAULT;
    private static final byte[][] impTabL_NUMBERS_SPECIAL;
    private static final com.ibm.icu.text.Bidi$ImpTabPair impTab_NUMBERS_SPECIAL;
    private static final byte[][] impTabL_GROUP_NUMBERS_WITH_R;
    private static final byte[][] impTabR_GROUP_NUMBERS_WITH_R;
    private static final com.ibm.icu.text.Bidi$ImpTabPair impTab_GROUP_NUMBERS_WITH_R;
    private static final byte[][] impTabL_INVERSE_NUMBERS_AS_L;
    private static final byte[][] impTabR_INVERSE_NUMBERS_AS_L;
    private static final com.ibm.icu.text.Bidi$ImpTabPair impTab_INVERSE_NUMBERS_AS_L;
    private static final byte[][] impTabR_INVERSE_LIKE_DIRECT;
    private static final short[] impAct1;
    private static final com.ibm.icu.text.Bidi$ImpTabPair impTab_INVERSE_LIKE_DIRECT;
    private static final byte[][] impTabL_INVERSE_LIKE_DIRECT_WITH_MARKS;
    private static final byte[][] impTabR_INVERSE_LIKE_DIRECT_WITH_MARKS;
    private static final short[] impAct2;
    private static final short[] impAct3;
    private static final com.ibm.icu.text.Bidi$ImpTabPair impTab_INVERSE_LIKE_DIRECT_WITH_MARKS;
    private static final com.ibm.icu.text.Bidi$ImpTabPair impTab_INVERSE_FOR_NUMBERS_SPECIAL;
    private static final byte[][] impTabL_INVERSE_FOR_NUMBERS_SPECIAL_WITH_MARKS;
    private static final com.ibm.icu.text.Bidi$ImpTabPair impTab_INVERSE_FOR_NUMBERS_SPECIAL_WITH_MARKS;
    static final int FIRSTALLOC = 10;
    public static final int DIRECTION_LEFT_TO_RIGHT = 0;
    public static final int DIRECTION_RIGHT_TO_LEFT = 1;
    public static final int DIRECTION_DEFAULT_LEFT_TO_RIGHT = 126;
    public static final int DIRECTION_DEFAULT_RIGHT_TO_LEFT = 127;

    // ========== МЕТОДЫ ==========

    static int DirPropFlag(byte arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean testDirPropFlagAt(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.Bidi.DirPropFlag
        // Доступ к полям: com.ibm.icu.text.Bidi.dirProps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static final int DirPropFlagLR(byte arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.text.Bidi.DirPropFlagLR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final int DirPropFlagE(byte arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.text.Bidi.DirPropFlagE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final int DirPropFlagO(byte arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.text.Bidi.DirPropFlagO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final byte DirFromStrong(byte arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static final byte NoOverride(byte arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte GetLRFromLevel(byte arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean IsDefaultLevel(byte arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean IsBidiControlChar(int arg0) {
        // Байткод инструкций: 25
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void verifyValidPara() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.text.Bidi.paraBidi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void verifyValidParaOrLine() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.text.Bidi.paraBidi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void verifyRange(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "Value ", " is out of range ", " to "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Bidi() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Bidi(int arg0, int arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.BidiRun.<init>, com.ibm.icu.text.Bidi$InsertPoints.<init>, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.Bidi.getInitialDirPropsMemory и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.dirPropsMemory, com.ibm.icu.text.Bidi.levelsMemory, com.ibm.icu.text.Bidi.paras_limit, com.ibm.icu.text.Bidi.paras_level, com.ibm.icu.text.Bidi.runsMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object getMemory(java.lang.String arg0, java.lang.Object arg1, java.lang.Class arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 49
        // Строковые константы: "Failed to allocate memory for ", "Failed to allocate memory for "
        // Вызовы методов: java.lang.reflect.Array.getLength, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.OutOfMemoryError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getDirPropsMemory(boolean arg0, int arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "DirProps"
        // Вызовы методов: com.ibm.icu.text.Bidi.getMemory
        // Доступ к полям: com.ibm.icu.text.Bidi.dirPropsMemory, java.lang.Byte.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void getDirPropsMemory(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Bidi.getDirPropsMemory
        // Доступ к полям: com.ibm.icu.text.Bidi.mayAllocateText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getLevelsMemory(boolean arg0, int arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Levels"
        // Вызовы методов: com.ibm.icu.text.Bidi.getMemory
        // Доступ к полям: com.ibm.icu.text.Bidi.levelsMemory, java.lang.Byte.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void getLevelsMemory(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Bidi.getLevelsMemory
        // Доступ к полям: com.ibm.icu.text.Bidi.mayAllocateText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getRunsMemory(boolean arg0, int arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "Runs"
        // Вызовы методов: com.ibm.icu.text.Bidi.getMemory
        // Доступ к полям: com.ibm.icu.text.Bidi.runsMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void getRunsMemory(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Bidi.getRunsMemory
        // Доступ к полям: com.ibm.icu.text.Bidi.mayAllocateRuns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getInitialDirPropsMemory(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.getDirPropsMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getInitialLevelsMemory(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.getLevelsMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getInitialRunsMemory(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.getRunsMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setInverse(boolean arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.text.Bidi.isInverse, com.ibm.icu.text.Bidi.reorderingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isInverse() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Bidi.isInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setReorderingMode(int arg0) {
        // Байткод инструкций: 22
        // Доступ к полям: com.ibm.icu.text.Bidi.reorderingMode, com.ibm.icu.text.Bidi.isInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getReorderingMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Bidi.reorderingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setReorderingOptions(int arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: com.ibm.icu.text.Bidi.reorderingOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getReorderingOptions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Bidi.reorderingOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte getBaseDirection(java.lang.CharSequence arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.lang.UCharacter.codePointAt, com.ibm.icu.lang.UCharacter.getDirectionality, com.ibm.icu.lang.UCharacter.offsetByCodePoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte firstL_R_AL() {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointAt, java.lang.Character.charCount, com.ibm.icu.text.Bidi.getCustomizedClass и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.prologue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void checkParaCount() {
        // Байткод инструкций: 58
        // Строковые константы: "Failed to allocate memory for ..."
        // Вызовы методов: java.lang.OutOfMemoryError.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.paraCount, com.ibm.icu.text.Bidi.paras_level, com.ibm.icu.text.Bidi.paras_limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getDirProps() {
        // Байткод инструкций: 572
        // Вызовы методов: com.ibm.icu.text.Bidi.IsDefaultLevel, com.ibm.icu.text.Bidi.firstL_R_AL, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.Bidi.getCustomizedClass и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.flags, com.ibm.icu.text.Bidi.paraLevel, com.ibm.icu.text.Bidi.reorderingMode, com.ibm.icu.text.Bidi.lastArabicPos, com.ibm.icu.text.Bidi.reorderingOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte GetParaLevelAt(int arg0) {
        // Байткод инструкций: 47
        // Доступ к полям: com.ibm.icu.text.Bidi.defaultParaLevel, com.ibm.icu.text.Bidi.paras_limit, com.ibm.icu.text.Bidi.paraLevel, com.ibm.icu.text.Bidi.paraCount, com.ibm.icu.text.Bidi.paras_level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void bracketInit(com.ibm.icu.text.Bidi$BracketData arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: com.ibm.icu.text.Bidi$IsoRun.<init>, com.ibm.icu.text.Bidi.GetParaLevelAt и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$IsoRun.start, com.ibm.icu.text.Bidi$IsoRun.limit, com.ibm.icu.text.Bidi$IsoRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bracketProcessB(com.ibm.icu.text.Bidi$BracketData arg0, byte arg1) {
        // Байткод инструкций: 43
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$IsoRun.limit, com.ibm.icu.text.Bidi$IsoRun.level, com.ibm.icu.text.Bidi$IsoRun.contextDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bracketProcessBoundary(com.ibm.icu.text.Bidi$BracketData arg0, int arg1, byte arg2, byte arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.text.Bidi.DirPropFlag, com.ibm.icu.text.Bidi.NoOverride
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi.dirProps, com.ibm.icu.text.Bidi.MASK_ISO, com.ibm.icu.text.Bidi$IsoRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bracketProcessLRI_RLI(com.ibm.icu.text.Bidi$BracketData arg0, byte arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: com.ibm.icu.text.Bidi$IsoRun.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi$IsoRun.lastBase, com.ibm.icu.text.Bidi$IsoRun.limit, com.ibm.icu.text.Bidi$IsoRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bracketProcessPDI(com.ibm.icu.text.Bidi$BracketData arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$IsoRun.lastBase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bracketAddOpening(com.ibm.icu.text.Bidi$BracketData arg0, char arg1, int arg2) {
        // Байткод инструкций: 88
        // Строковые константы: "Failed to allocate memory for ..."
        // Вызовы методов: java.lang.OutOfMemoryError.<init>, java.lang.System.arraycopy, com.ibm.icu.text.Bidi$Opening.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi$IsoRun.limit, com.ibm.icu.text.Bidi$BracketData.openings, com.ibm.icu.text.Bidi$Opening.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fixN0c(com.ibm.icu.text.Bidi$BracketData arg0, int arg1, int arg2, byte arg3) {
        // Байткод инструкций: 80
        // Вызовы методов: com.ibm.icu.text.Bidi.fixN0c и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi$IsoRun.limit, com.ibm.icu.text.Bidi$BracketData.openings, com.ibm.icu.text.Bidi$Opening.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte bracketProcessClosing(com.ibm.icu.text.Bidi$BracketData arg0, int arg1, int arg2) {
        // Байткод инструкций: 189
        // Вызовы методов: com.ibm.icu.text.Bidi.fixN0c и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi$BracketData.openings, com.ibm.icu.text.Bidi$IsoRun.level, com.ibm.icu.text.Bidi$Opening.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void bracketProcessChar(com.ibm.icu.text.Bidi$BracketData arg0, int arg1) {
        // Байткод инструкций: 375
        // Вызовы методов: com.ibm.icu.text.Bidi.bracketProcessClosing, com.ibm.icu.text.Bidi.DirPropFlag, com.ibm.icu.lang.UCharacter.getBidiPairedBracket, com.ibm.icu.lang.UCharacter.getIntPropertyValue, com.ibm.icu.text.Bidi.bracketAddOpening и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi$BracketData.isoRuns, com.ibm.icu.text.Bidi$BracketData.isoRunLast, com.ibm.icu.text.Bidi.dirProps, com.ibm.icu.text.Bidi.text, com.ibm.icu.text.Bidi$IsoRun.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte directionFromFlags() {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.Bidi.DirPropFlag
        // Доступ к полям: com.ibm.icu.text.Bidi.flags, com.ibm.icu.text.Bidi.MASK_RTL, com.ibm.icu.text.Bidi.MASK_POSSIBLE_N, com.ibm.icu.text.Bidi.MASK_LTR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte resolveExplicitLevels() {
        // Байткод инструкций: 715
        // Вызовы методов: com.ibm.icu.text.Bidi.GetParaLevelAt, com.ibm.icu.text.Bidi.directionFromFlags, com.ibm.icu.text.Bidi$BracketData.<init>, com.ibm.icu.text.Bidi.bracketInit, com.ibm.icu.text.Bidi.bracketProcessB и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.isolateCount, com.ibm.icu.text.Bidi.reorderingMode, com.ibm.icu.text.Bidi.paraCount, com.ibm.icu.text.Bidi.paras_limit, com.ibm.icu.text.Bidi.paras_level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte checkExplicitLevels() {
        // Байткод инструкций: 182
        // Строковые константы: "level ", " out of bounds at "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.Bidi.DirPropFlagO и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.flags, com.ibm.icu.text.Bidi.isolateCount, com.ibm.icu.text.Bidi.paras_limit, com.ibm.icu.text.Bidi.paraLevel, com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short GetStateProps(short arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short GetActionProps(short arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short GetState(byte arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static short GetAction(byte arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addPoint(int arg0, int arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: com.ibm.icu.text.Bidi$Point.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.insertPoints, com.ibm.icu.text.Bidi$InsertPoints.points, com.ibm.icu.text.Bidi$InsertPoints.size, com.ibm.icu.text.Bidi$Point.pos, com.ibm.icu.text.Bidi$Point.flag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setLevelsOutsideIsolates(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 39
        // Доступ к полям: com.ibm.icu.text.Bidi.dirProps, com.ibm.icu.text.Bidi.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processPropertySeq(com.ibm.icu.text.Bidi$LevState arg0, short arg1, int arg2, int arg3) {
        // Байткод инструкций: 530
        // Строковые константы: "Internal ICU error in processP..."
        // Вызовы методов: com.ibm.icu.text.Bidi.GetState, com.ibm.icu.text.Bidi.GetAction, com.ibm.icu.text.Bidi.setLevelsOutsideIsolates, com.ibm.icu.text.Bidi.addPoint, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi$LevState.impTab, com.ibm.icu.text.Bidi$LevState.impAct, com.ibm.icu.text.Bidi$LevState.state, com.ibm.icu.text.Bidi$LevState.startON, com.ibm.icu.text.Bidi$LevState.runLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte lastL_R_AL() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointBefore, java.lang.Character.charCount, com.ibm.icu.text.Bidi.getCustomizedClass
        // Доступ к полям: com.ibm.icu.text.Bidi.prologue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte firstL_R_AL_EN_AN() {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointAt, java.lang.Character.charCount, com.ibm.icu.text.Bidi.getCustomizedClass и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.epilogue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void resolveImplicitLevels(int arg0, int arg1, short arg2, short arg3) {
        // Байткод инструкций: 477
        // Строковые константы: "Internal ICU error in resolveI..."
        // Вызовы методов: com.ibm.icu.text.Bidi$LevState.<init>, com.ibm.icu.text.Bidi.GetParaLevelAt, com.ibm.icu.text.Bidi.lastL_R_AL, com.ibm.icu.text.Bidi.processPropertySeq, com.ibm.icu.text.Bidi.DirPropFlag и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.lastArabicPos, com.ibm.icu.text.Bidi.reorderingMode, com.ibm.icu.text.Bidi$LevState.startL2EN, com.ibm.icu.text.Bidi$LevState.lastStrongRTL, com.ibm.icu.text.Bidi$LevState.runStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void adjustWSLevels() {
        // Байткод инструкций: 103
        // Вызовы методов: com.ibm.icu.text.Bidi.DirPropFlag, com.ibm.icu.text.Bidi.GetParaLevelAt и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.flags, com.ibm.icu.text.Bidi.MASK_WS, com.ibm.icu.text.Bidi.trailingWSStart, com.ibm.icu.text.Bidi.dirProps, com.ibm.icu.text.Bidi.orderParagraphsLTR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContext(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.ibm.icu.text.Bidi.prologue, com.ibm.icu.text.Bidi.epilogue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setParaSuccess() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.Bidi.prologue, com.ibm.icu.text.Bidi.epilogue, com.ibm.icu.text.Bidi.paraBidi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int Bidi_Min(int arg0, int arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int Bidi_Abs(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void setParaRunsOnly(char[] arg0, byte arg1) {
        // Байткод инструкций: 549
        // Вызовы методов: com.ibm.icu.text.Bidi.setPara, com.ibm.icu.text.Bidi.getLevels, java.lang.System.arraycopy, com.ibm.icu.text.Bidi.writeReordered, com.ibm.icu.text.Bidi.getVisualMap и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.reorderingMode, com.ibm.icu.text.Bidi.reorderingOptions, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.trailingWSStart, com.ibm.icu.text.Bidi.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPara(java.lang.String arg0, byte arg1, byte[] arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.Bidi.setPara, java.lang.String.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPara(char[] arg0, byte arg1, byte[] arg2) {
        // Байткод инструкций: 551
        // Строковые константы: "Internal ICU error in setPara"
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.Bidi.setParaRunsOnly, com.ibm.icu.text.Bidi.IsDefaultLevel, com.ibm.icu.text.Bidi.DirPropFlagLR, com.ibm.icu.text.Bidi.setParaSuccess и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.reorderingMode, com.ibm.icu.text.Bidi.paraBidi, com.ibm.icu.text.Bidi.text, com.ibm.icu.text.Bidi.resultLength, com.ibm.icu.text.Bidi.originalLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPara(java.text.AttributedCharacterIterator arg0) {
        // Байткод инструкций: 110
        // Числовые константы: 65535
        // Вызовы методов: java.text.AttributedCharacterIterator.getAttribute, java.lang.Boolean.equals, java.text.AttributedCharacterIterator.getEndIndex, java.text.AttributedCharacterIterator.getBeginIndex, java.text.AttributedCharacterIterator.first и другие...
        // Доступ к полям: java.awt.font.TextAttribute.RUN_DIRECTION, java.awt.font.TextAttribute.RUN_DIRECTION_LTR, java.awt.font.TextAttribute.BIDI_EMBEDDING, java.awt.font.TextAttribute.NUMERIC_SHAPING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void orderParagraphsLTR(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.Bidi.orderParagraphsLTR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOrderParagraphsLTR() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Bidi.orderParagraphsLTR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getDirection() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine
        // Доступ к полям: com.ibm.icu.text.Bidi.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getTextAsString() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, java.lang.String.<init>
        // Доступ к полям: com.ibm.icu.text.Bidi.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[] getText() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine
        // Доступ к полям: com.ibm.icu.text.Bidi.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLength() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine
        // Доступ к полям: com.ibm.icu.text.Bidi.originalLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getProcessedLength() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine
        // Доступ к полям: com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getResultLength() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine
        // Доступ к полям: com.ibm.icu.text.Bidi.resultLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getParaLevel() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine
        // Доступ к полям: com.ibm.icu.text.Bidi.paraLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int countParagraphs() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine
        // Доступ к полям: com.ibm.icu.text.Bidi.paraCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.BidiRun getParagraphByIndex(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.BidiRun.<init>, com.ibm.icu.text.Bidi.GetParaLevelAt
        // Доступ к полям: com.ibm.icu.text.Bidi.paraCount, com.ibm.icu.text.Bidi.paraBidi, com.ibm.icu.text.Bidi.paras_limit, com.ibm.icu.text.BidiRun.start, com.ibm.icu.text.BidiRun.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.BidiRun getParagraph(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.Bidi.getParagraphByIndex
        // Доступ к полям: com.ibm.icu.text.Bidi.paraBidi, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.paras_limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getParagraphIndex(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.Bidi.verifyRange
        // Доступ к полям: com.ibm.icu.text.Bidi.paraBidi, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.paras_limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setCustomClassifier(com.ibm.icu.text.BidiClassifier arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.Bidi.customClassifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.BidiClassifier getCustomClassifier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Bidi.customClassifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCustomizedClass(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.BidiClassifier.classify, com.ibm.icu.impl.UBiDiProps.getClass
        // Доступ к полям: com.ibm.icu.text.Bidi.customClassifier, com.ibm.icu.text.Bidi.bdp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.Bidi setLine(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidPara, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.Bidi.getParagraphIndex, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.BidiLine.setLine
        // Доступ к полям: com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getLevelAt(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.BidiLine.getLevelAt
        // Доступ к полям: com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] getLevels() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.BidiLine.getLevels
        // Доступ к полям: com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.BidiRun getLogicalRun(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.BidiLine.getLogicalRun
        // Доступ к полям: com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int countRuns() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.BidiLine.getRuns
        // Доступ к полям: com.ibm.icu.text.Bidi.runCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.BidiRun getVisualRun(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.BidiLine.getRuns, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.BidiLine.getVisualRun
        // Доступ к полям: com.ibm.icu.text.Bidi.runCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getVisualIndex(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.BidiLine.getVisualIndex
        // Доступ к полям: com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLogicalIndex(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.BidiLine.getRuns, com.ibm.icu.text.BidiLine.getLogicalIndex
        // Доступ к полям: com.ibm.icu.text.Bidi.resultLength, com.ibm.icu.text.Bidi.insertPoints, com.ibm.icu.text.Bidi$InsertPoints.size, com.ibm.icu.text.Bidi.controlCount, com.ibm.icu.text.Bidi.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] getLogicalMap() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.Bidi.countRuns, com.ibm.icu.text.BidiLine.getLogicalMap
        // Доступ к полям: com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getVisualMap() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.Bidi.countRuns, com.ibm.icu.text.BidiLine.getVisualMap
        // Доступ к полям: com.ibm.icu.text.Bidi.resultLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] reorderLogical(byte[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiLine.reorderLogical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] reorderVisual(byte[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiLine.reorderVisual
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] invertMap(int[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.BidiLine.invertMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Bidi(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.toCharArray, java.lang.String.length, com.ibm.icu.text.Bidi.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Bidi(java.text.AttributedCharacterIterator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Bidi.<init>, com.ibm.icu.text.Bidi.setPara
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Bidi(char[] arg0, int arg1, byte[] arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 86
        // Вызовы методов: com.ibm.icu.text.Bidi.<init>, com.ibm.icu.text.Bidi.setPara, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.Bidi createLineBidi(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Bidi.setLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isMixed() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.Bidi.isLeftToRight, com.ibm.icu.text.Bidi.isRightToLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLeftToRight() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.Bidi.getDirection
        // Доступ к полям: com.ibm.icu.text.Bidi.paraLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRightToLeft() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.Bidi.getDirection
        // Доступ к полям: com.ibm.icu.text.Bidi.paraLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean baseIsLeftToRight() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.Bidi.getParaLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getBaseLevel() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.Bidi.getParaLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRunCount() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.Bidi.countRuns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void getLogicalToVisualRunsMap() {
        // Байткод инструкций: 73
        // Числовые константы: -1
        // Вызовы методов: com.ibm.icu.text.Bidi.countRuns, java.util.Arrays.sort и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.isGoodLogicalToVisualRunsMap, com.ibm.icu.text.Bidi.logicalToVisualRunsMap, com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRunLevel(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.BidiLine.getRuns, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.Bidi.getLogicalToVisualRunsMap
        // Доступ к полям: com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.logicalToVisualRunsMap, com.ibm.icu.text.BidiRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRunStart(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.BidiLine.getRuns, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.Bidi.getLogicalToVisualRunsMap
        // Доступ к полям: com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.logicalToVisualRunsMap, com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRunLimit(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.BidiLine.getRuns, com.ibm.icu.text.Bidi.verifyRange, com.ibm.icu.text.Bidi.getLogicalToVisualRunsMap
        // Доступ к полям: com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.Bidi.logicalToVisualRunsMap, com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.BidiRun.limit, com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean requiresBidi(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Числовые константы: 57378, 57378
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getDirection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void reorderVisually(byte[] arg0, int arg1, java.lang.Object[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.System.arraycopy, com.ibm.icu.text.Bidi.reorderVisual
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String writeReordered(int arg0) {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.Bidi.verifyValidParaOrLine, com.ibm.icu.text.BidiWriter.writeReordered
        // Доступ к полям: com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String writeReverse(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 17
        // Строковые константы: ""
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.length, com.ibm.icu.text.BidiWriter.writeReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
