package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationKeys.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationKeys {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.impl.coll.CollationKeys$LevelCallback SIMPLE_LEVEL_FALLBACK;
    private static final int SEC_COMMON_LOW = 5;
    private static final int SEC_COMMON_MIDDLE = 37;
    static final int SEC_COMMON_HIGH = 69;
    private static final int SEC_COMMON_MAX_COUNT = 33;
    private static final int CASE_LOWER_FIRST_COMMON_LOW = 1;
    private static final int CASE_LOWER_FIRST_COMMON_MIDDLE = 7;
    private static final int CASE_LOWER_FIRST_COMMON_HIGH = 13;
    private static final int CASE_LOWER_FIRST_COMMON_MAX_COUNT = 7;
    private static final int CASE_UPPER_FIRST_COMMON_LOW = 3;
    private static final int CASE_UPPER_FIRST_COMMON_HIGH = 15;
    private static final int CASE_UPPER_FIRST_COMMON_MAX_COUNT = 13;
    private static final int TER_ONLY_COMMON_LOW = 5;
    private static final int TER_ONLY_COMMON_MIDDLE = 101;
    private static final int TER_ONLY_COMMON_HIGH = 197;
    private static final int TER_ONLY_COMMON_MAX_COUNT = 97;
    private static final int TER_LOWER_FIRST_COMMON_LOW = 5;
    private static final int TER_LOWER_FIRST_COMMON_MIDDLE = 37;
    private static final int TER_LOWER_FIRST_COMMON_HIGH = 69;
    private static final int TER_LOWER_FIRST_COMMON_MAX_COUNT = 33;
    private static final int TER_UPPER_FIRST_COMMON_LOW = 133;
    private static final int TER_UPPER_FIRST_COMMON_MIDDLE = 165;
    private static final int TER_UPPER_FIRST_COMMON_HIGH = 197;
    private static final int TER_UPPER_FIRST_COMMON_MAX_COUNT = 33;
    private static final int QUAT_COMMON_LOW = 28;
    private static final int QUAT_COMMON_MIDDLE = 140;
    private static final int QUAT_COMMON_HIGH = 252;
    private static final int QUAT_COMMON_MAX_COUNT = 113;
    private static final int QUAT_SHIFTED_LIMIT_BYTE = 27;
    private static final int[] levelMasks;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel getSortKeyLevel(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.coll.CollationKeys$SortKeyLevel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CollationKeys() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeSortKeyUpToQuaternary(com.ibm.icu.impl.coll.CollationIterator arg0, boolean[] arg1, com.ibm.icu.impl.coll.CollationSettings arg2, com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink arg3, int arg4, com.ibm.icu.impl.coll.CollationKeys$LevelCallback arg5, boolean arg6) {
        // Байткод инструкций: 1021
        // Числовые константы: 33554432, 33554432, 33554432, 33554432, 49152 и еще 9
        // Вызовы методов: com.ibm.icu.impl.coll.CollationSettings.getStrength, com.ibm.icu.impl.coll.CollationSettings.getTertiaryMask, com.ibm.icu.impl.coll.CollationKeys.getSortKeyLevel, com.ibm.icu.impl.coll.CollationIterator.clearCEsIfNoneRemaining, com.ibm.icu.impl.coll.CollationIterator.nextCE и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options, com.ibm.icu.impl.coll.CollationKeys.levelMasks, com.ibm.icu.impl.coll.CollationSettings.variableTop, com.ibm.icu.impl.coll.CollationKeys.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
