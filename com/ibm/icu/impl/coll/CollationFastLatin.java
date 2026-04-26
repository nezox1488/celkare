package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationFastLatin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationFastLatin {

    // ========== ПОЛЯ ==========
    public static final int VERSION = 2;
    public static final int LATIN_MAX = 383;
    public static final int LATIN_LIMIT = 384;
    static final int LATIN_MAX_UTF8_LEAD = 197;
    static final int PUNCT_START = 8192;
    static final int PUNCT_LIMIT = 8256;
    static final int NUM_FAST_CHARS = 448;
    static final int SHORT_PRIMARY_MASK = 64512;
    static final int INDEX_MASK = 1023;
    static final int SECONDARY_MASK = 992;
    static final int CASE_MASK = 24;
    static final int LONG_PRIMARY_MASK = 65528;
    static final int TERTIARY_MASK = 7;
    static final int CASE_AND_TERTIARY_MASK = 31;
    static final int TWO_SHORT_PRIMARIES_MASK = -67044352;
    static final int TWO_LONG_PRIMARIES_MASK = -458760;
    static final int TWO_SECONDARIES_MASK = 65012704;
    static final int TWO_CASES_MASK = 1572888;
    static final int TWO_TERTIARIES_MASK = 458759;
    static final int CONTRACTION = 1024;
    static final int EXPANSION = 2048;
    static final int MIN_LONG = 3072;
    static final int LONG_INC = 8;
    static final int MAX_LONG = 4088;
    static final int MIN_SHORT = 4096;
    static final int SHORT_INC = 1024;
    static final int MAX_SHORT = 64512;
    static final int MIN_SEC_BEFORE = 0;
    static final int SEC_INC = 32;
    static final int MAX_SEC_BEFORE = 128;
    static final int COMMON_SEC = 160;
    static final int MIN_SEC_AFTER = 192;
    static final int MAX_SEC_AFTER = 352;
    static final int MIN_SEC_HIGH = 384;
    static final int MAX_SEC_HIGH = 992;
    static final int SEC_OFFSET = 32;
    static final int COMMON_SEC_PLUS_OFFSET = 192;
    static final int TWO_SEC_OFFSETS = 2097184;
    static final int TWO_COMMON_SEC_PLUS_OFFSET = 12583104;
    static final int LOWER_CASE = 8;
    static final int TWO_LOWER_CASES = 524296;
    static final int COMMON_TER = 0;
    static final int MAX_TER_AFTER = 7;
    static final int TER_OFFSET = 32;
    static final int COMMON_TER_PLUS_OFFSET = 32;
    static final int TWO_TER_OFFSETS = 2097184;
    static final int TWO_COMMON_TER_PLUS_OFFSET = 2097184;
    static final int MERGE_WEIGHT = 3;
    static final int EOS = 2;
    static final int BAIL_OUT = 1;
    static final int CONTR_CHAR_MASK = 511;
    static final int CONTR_LENGTH_SHIFT = 9;
    public static final int BAIL_OUT_RESULT = -2;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static int getCharIndex(char arg0) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getOptions(com.ibm.icu.impl.coll.CollationData arg0, com.ibm.icu.impl.coll.CollationSettings arg1, char[] arg2) {
        // Байткод инструкций: 239
        // Числовые константы: 64512, 65528
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationSettings.getMaxVariable, com.ibm.icu.impl.coll.CollationSettings.hasReordering, com.ibm.icu.impl.coll.CollationData.getFirstPrimaryForGroup, com.ibm.icu.impl.coll.CollationSettings.reorder и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.fastLatinTableHeader, com.ibm.icu.impl.coll.CollationFastLatin.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.options, com.ibm.icu.impl.coll.CollationData.fastLatinTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compareUTF16(char[] arg0, char[] arg1, int arg2, java.lang.CharSequence arg3, java.lang.CharSequence arg4, int arg5) {
        // Байткод инструкций: 1131
        // Числовые константы: 65535, 64512, 65528, -1, 64512 и еще 20
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.coll.CollationFastLatin.lookup, com.ibm.icu.impl.coll.CollationFastLatin.nextPair, com.ibm.icu.impl.coll.CollationFastLatin.getPrimaries и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int lookup(char[] arg0, int arg1) {
        // Байткод инструкций: 39
        // Числовые константы: 65534, 65535, 64680
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatin.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long nextPair(char[] arg0, int arg1, int arg2, java.lang.CharSequence arg3, int arg4) {
        // Байткод инструкций: 166
        // Числовые константы: 65534, 65535, -1
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int getPrimaries(int arg0, int arg1) {
        // Байткод инструкций: 28
        // Числовые константы: 65535, -67044352, -458760
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getSecondariesFromOneShortCE(int arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getSecondaries(int arg0, int arg1) {
        // Байткод инструкций: 62
        // Числовые константы: 65535, 65535, 65012704, 2097184, 12583104
        // Вызовы методов: com.ibm.icu.impl.coll.CollationFastLatin.getSecondariesFromOneShortCE, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatin.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getCases(int arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 87
        // Числовые константы: 65535, 524288, 65535, -67108864, 1572888 и еще 1
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatin.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getTertiaries(int arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 127
        // Числовые константы: 65535, 2621440, 2097152, 65535, 2031647 и еще 5
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatin.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getQuaternaries(int arg0, int arg1) {
        // Байткод инструкций: 63
        // Числовые константы: 65535, -67044352, 64512, 64512, 65528 и еще 3
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatin.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private CollationFastLatin() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
