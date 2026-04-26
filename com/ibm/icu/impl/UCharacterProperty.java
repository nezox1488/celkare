package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UCharacterProperty.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UCharacterProperty {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.impl.UCharacterProperty INSTANCE;
    public com.ibm.icu.impl.Trie2_16 m_trie_;
    public com.ibm.icu.util.VersionInfo m_unicodeVersion_;
    public static final char LATIN_CAPITAL_LETTER_I_WITH_DOT_ABOVE_ = 304;
    public static final char LATIN_SMALL_LETTER_DOTLESS_I_ = 305;
    public static final char LATIN_SMALL_LETTER_I_ = 105;
    public static final int TYPE_MASK = 31;
    public static final int SRC_NONE = 0;
    public static final int SRC_CHAR = 1;
    public static final int SRC_PROPSVEC = 2;
    public static final int SRC_NAMES = 3;
    public static final int SRC_CASE = 4;
    public static final int SRC_BIDI = 5;
    public static final int SRC_CHAR_AND_PROPSVEC = 6;
    public static final int SRC_CASE_AND_NORM = 7;
    public static final int SRC_NFC = 8;
    public static final int SRC_NFKC = 9;
    public static final int SRC_NFKC_CF = 10;
    public static final int SRC_NFC_CANON_ITER = 11;
    public static final int SRC_INPC = 12;
    public static final int SRC_INSC = 13;
    public static final int SRC_VO = 14;
    public static final int SRC_COUNT = 15;
    static final int MY_MASK = 30;
    private static final int GC_CN_MASK;
    private static final int GC_CC_MASK;
    private static final int GC_CS_MASK;
    private static final int GC_ZS_MASK;
    private static final int GC_ZL_MASK;
    private static final int GC_ZP_MASK;
    private static final int GC_Z_MASK;
    com.ibm.icu.impl.UCharacterProperty$BinaryProperty[] binProps;
    private static final int[] gcbToHst;
    com.ibm.icu.impl.UCharacterProperty$IntProperty[] intProps;
    com.ibm.icu.impl.Trie2_16 m_additionalTrie_;
    int[] m_additionalVectors_;
    int m_additionalColumnsCount_;
    int m_maxBlockScriptValue_;
    int m_maxJTGValue_;
    public char[] m_scriptExtensions_;
    private static final java.lang.String DATA_FILE_NAME_ = "uprops.icu";
    private static final int NUMERIC_TYPE_VALUE_SHIFT_ = 6;
    private static final int NTV_NONE_ = 0;
    private static final int NTV_DECIMAL_START_ = 1;
    private static final int NTV_DIGIT_START_ = 11;
    private static final int NTV_NUMERIC_START_ = 21;
    private static final int NTV_FRACTION_START_ = 176;
    private static final int NTV_LARGE_START_ = 480;
    private static final int NTV_BASE60_START_ = 768;
    private static final int NTV_FRACTION20_START_ = 804;
    private static final int NTV_FRACTION32_START_ = 828;
    private static final int NTV_RESERVED_START_ = 844;
    public static final int SCRIPT_X_MASK = 15728895;
    public static final int SCRIPT_HIGH_MASK = 3145728;
    public static final int SCRIPT_HIGH_SHIFT = 12;
    public static final int MAX_SCRIPT = 1023;
    private static final int EAST_ASIAN_MASK_ = 917504;
    private static final int EAST_ASIAN_SHIFT_ = 17;
    private static final int BLOCK_MASK_ = 130816;
    private static final int BLOCK_SHIFT_ = 8;
    public static final int SCRIPT_LOW_MASK = 255;
    public static final int SCRIPT_X_WITH_COMMON = 4194304;
    public static final int SCRIPT_X_WITH_INHERITED = 8388608;
    public static final int SCRIPT_X_WITH_OTHER = 12582912;
    private static final int WHITE_SPACE_PROPERTY_ = 0;
    private static final int DASH_PROPERTY_ = 1;
    private static final int HYPHEN_PROPERTY_ = 2;
    private static final int QUOTATION_MARK_PROPERTY_ = 3;
    private static final int TERMINAL_PUNCTUATION_PROPERTY_ = 4;
    private static final int MATH_PROPERTY_ = 5;
    private static final int HEX_DIGIT_PROPERTY_ = 6;
    private static final int ASCII_HEX_DIGIT_PROPERTY_ = 7;
    private static final int ALPHABETIC_PROPERTY_ = 8;
    private static final int IDEOGRAPHIC_PROPERTY_ = 9;
    private static final int DIACRITIC_PROPERTY_ = 10;
    private static final int EXTENDER_PROPERTY_ = 11;
    private static final int NONCHARACTER_CODE_POINT_PROPERTY_ = 12;
    private static final int GRAPHEME_EXTEND_PROPERTY_ = 13;
    private static final int GRAPHEME_LINK_PROPERTY_ = 14;
    private static final int IDS_BINARY_OPERATOR_PROPERTY_ = 15;
    private static final int IDS_TRINARY_OPERATOR_PROPERTY_ = 16;
    private static final int RADICAL_PROPERTY_ = 17;
    private static final int UNIFIED_IDEOGRAPH_PROPERTY_ = 18;
    private static final int DEFAULT_IGNORABLE_CODE_POINT_PROPERTY_ = 19;
    private static final int DEPRECATED_PROPERTY_ = 20;
    private static final int LOGICAL_ORDER_EXCEPTION_PROPERTY_ = 21;
    private static final int XID_START_PROPERTY_ = 22;
    private static final int XID_CONTINUE_PROPERTY_ = 23;
    private static final int ID_START_PROPERTY_ = 24;
    private static final int ID_CONTINUE_PROPERTY_ = 25;
    private static final int GRAPHEME_BASE_PROPERTY_ = 26;
    private static final int S_TERM_PROPERTY_ = 27;
    private static final int VARIATION_SELECTOR_PROPERTY_ = 28;
    private static final int PATTERN_SYNTAX = 29;
    private static final int PATTERN_WHITE_SPACE = 30;
    private static final int PREPENDED_CONCATENATION_MARK = 31;
    private static final int PROPS_2_EXTENDED_PICTOGRAPHIC = 26;
    private static final int PROPS_2_EMOJI_COMPONENT = 27;
    private static final int PROPS_2_EMOJI = 28;
    private static final int PROPS_2_EMOJI_PRESENTATION = 29;
    private static final int PROPS_2_EMOJI_MODIFIER = 30;
    private static final int PROPS_2_EMOJI_MODIFIER_BASE = 31;
    private static final int LB_MASK = 66060288;
    private static final int LB_SHIFT = 20;
    private static final int SB_MASK = 1015808;
    private static final int SB_SHIFT = 15;
    private static final int WB_MASK = 31744;
    private static final int WB_SHIFT = 10;
    private static final int GCB_MASK = 992;
    private static final int GCB_SHIFT = 5;
    private static final int DECOMPOSITION_TYPE_MASK_ = 31;
    private static final int FIRST_NIBBLE_SHIFT_ = 4;
    private static final int LAST_NIBBLE_MASK_ = 15;
    private static final int AGE_SHIFT_ = 24;
    private static final int DATA_FORMAT = 1431335535;
    private static final int TAB = 9;
    private static final int CR = 13;
    private static final int U_A = 65;
    private static final int U_F = 70;
    private static final int U_Z = 90;
    private static final int U_a = 97;
    private static final int U_f = 102;
    private static final int U_z = 122;
    private static final int DEL = 127;
    private static final int NL = 133;
    private static final int NBSP = 160;
    private static final int CGJ = 847;
    private static final int FIGURESP = 8199;
    private static final int HAIRSP = 8202;
    private static final int RLM = 8207;
    private static final int NNBSP = 8239;
    private static final int WJ = 8288;
    private static final int INHSWAP = 8298;
    private static final int NOMDIG = 8303;
    private static final int U_FW_A = 65313;
    private static final int U_FW_F = 65318;
    private static final int U_FW_Z = 65338;
    private static final int U_FW_a = 65345;
    private static final int U_FW_f = 65350;
    private static final int U_FW_z = 65370;
    private static final int ZWNBSP = 65279;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public final int getProperty(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.get
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.m_trie_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAdditional(int arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.Trie2_16.get
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.$assertionsDisabled, com.ibm.icu.impl.UCharacterProperty.m_additionalColumnsCount_, com.ibm.icu.impl.UCharacterProperty.m_additionalVectors_, com.ibm.icu.impl.UCharacterProperty.m_additionalTrie_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.util.VersionInfo getAge(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getAdditional, com.ibm.icu.util.VersionInfo.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final boolean isgraphPOSIX(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getType, com.ibm.icu.impl.UCharacterProperty.getMask
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.GC_CC_MASK, com.ibm.icu.impl.UCharacterProperty.GC_CS_MASK, com.ibm.icu.impl.UCharacterProperty.GC_CN_MASK, com.ibm.icu.impl.UCharacterProperty.GC_Z_MASK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasBinaryProperty(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty$BinaryProperty.contains
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.binProps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getType(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntPropertyValue(int arg0, int arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty$BinaryProperty.contains, com.ibm.icu.impl.UCharacterProperty$IntProperty.getValue, com.ibm.icu.impl.UCharacterProperty.getType, com.ibm.icu.impl.UCharacterProperty.getMask
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.binProps, com.ibm.icu.impl.UCharacterProperty.intProps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIntPropertyMaxValue(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty$IntProperty.getMaxValue
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.intProps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final int getSource(int arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty$BinaryProperty.getSource, com.ibm.icu.impl.UCharacterProperty$IntProperty.getSource и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.binProps, com.ibm.icu.impl.UCharacterProperty.intProps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxValues(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.m_maxBlockScriptValue_, com.ibm.icu.impl.UCharacterProperty.m_maxJTGValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int getMask(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getEuropeanDigit(int arg0) {
        // Байткод инструкций: 63
        // Числовые константы: 65313, 65370, 65338, 65345, 65338 и еще 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int digit(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getProperty, com.ibm.icu.impl.UCharacterProperty.getNumericTypeValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNumericValue(int arg0) {
        // Байткод инструкций: 135
        // Числовые константы: 12960000, 216000
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getProperty, com.ibm.icu.impl.UCharacterProperty.getNumericTypeValue, com.ibm.icu.impl.UCharacterProperty.getEuropeanDigit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getUnicodeNumericValue(int arg0) {
        // Байткод инструкций: 216
        // Числовые константы: -1.23456789E8, 10000.0, 1000.0, 100.0, 10.0 и еще 3
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getProperty, com.ibm.icu.impl.UCharacterProperty.getNumericTypeValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static final int getNumericTypeValue(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int ntvGetType(int arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int mergeScriptCodeOrIndex(int arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 3145728
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private UCharacterProperty() throws java.io.IOException {
        // Байткод инструкций: 959
        // Строковые константы: "binProps.length!=UProperty.BIN...", "intProps.length!=(UProperty.IN...", "uprops.icu" и еще 2
        // Числовые константы: 524288, 1048576, 67108864, 33554432, 16777216 и еще 23
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.UCharacterProperty$BinaryProperty.<init>, com.ibm.icu.impl.UCharacterProperty$1.<init>, com.ibm.icu.impl.UCharacterProperty$2.<init>, com.ibm.icu.impl.UCharacterProperty$3.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.binProps, com.ibm.icu.impl.UCharacterProperty.intProps, com.ibm.icu.impl.UCharacterProperty.m_unicodeVersion_, com.ibm.icu.impl.UCharacterProperty.m_additionalColumnsCount_, com.ibm.icu.impl.UCharacterProperty.m_maxBlockScriptValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.UnicodeSet addPropertyStarts(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 260
        // Числовые константы: 65279, 65280, 65345, 65371, 65313 и еще 7
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.UnicodeSet.add и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.m_trie_, com.ibm.icu.impl.Trie2$Range.leadSurrogate, com.ibm.icu.impl.Trie2$Range.startCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void upropsvec_addPropertyStarts(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.UnicodeSet.add
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.m_additionalColumnsCount_, com.ibm.icu.impl.UCharacterProperty.m_additionalTrie_, com.ibm.icu.impl.Trie2$Range.leadSurrogate, com.ibm.icu.impl.Trie2$Range.startCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.text.UnicodeSet ulayout_addPropertyStarts(int arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty$LayoutProps.addPropertyStarts
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty$LayoutProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.isgraphPOSIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$200(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getNumericTypeValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.ntvGetType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[] access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.gcbToHst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
