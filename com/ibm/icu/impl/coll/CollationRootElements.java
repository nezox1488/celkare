package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationRootElements.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationRootElements {

    // ========== ПОЛЯ ==========
    public static final long PRIMARY_SENTINEL = 4294967040;
    public static final int SEC_TER_DELTA_FLAG = 128;
    public static final int PRIMARY_STEP_MASK = 127;
    public static final int IX_FIRST_TERTIARY_INDEX = 0;
    static final int IX_FIRST_SECONDARY_INDEX = 1;
    static final int IX_FIRST_PRIMARY_INDEX = 2;
    static final int IX_COMMON_SEC_AND_TER_CE = 3;
    static final int IX_SEC_TER_BOUNDARIES = 4;
    static final int IX_COUNT = 5;
    private long[] elements;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CollationRootElements(long[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getTertiaryBoundary() {
        // Байткод инструкций: 10
        // Числовые константы: 65280
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long getFirstTertiaryCE() {
        // Байткод инструкций: 11
        // Числовые константы: -129
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getLastTertiaryCE() {
        // Байткод инструкций: 13
        // Числовые константы: -129
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getLastCommonSecondary() {
        // Байткод инструкций: 10
        // Числовые константы: 65280
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSecondaryBoundary() {
        // Байткод инструкций: 10
        // Числовые константы: 65280
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long getFirstSecondaryCE() {
        // Байткод инструкций: 11
        // Числовые константы: -129
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getLastSecondaryCE() {
        // Байткод инструкций: 13
        // Числовые константы: -129
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getFirstPrimary() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getFirstPrimaryCE() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRootElements.getFirstPrimary, com.ibm.icu.impl.coll.Collation.makeCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long lastCEWithPrimaryBefore(long arg0) {
        // Байткод инструкций: 140
        // Числовые константы: 4294967040, 127, 128, 4294967040, 83887360 и еще 7
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationRootElements.findP и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled, com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long firstCEWithPrimaryAtLeast(long arg0) {
        // Байткод инструкций: 52
        // Числовые константы: 4294967040, 128, 127, 83887360
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRootElements.findP, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements, com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long getPrimaryBefore(long arg0, boolean arg1) {
        // Байткод инструкций: 80
        // Числовые константы: 4294967040, 128, 4294967040, 65535
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRootElements.findPrimary, com.ibm.icu.impl.coll.CollationRootElements.isEndOfPrimaryRange, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.Collation.decTwoBytePrimaryByOneStep, com.ibm.icu.impl.coll.Collation.decThreeBytePrimaryByOneStep и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements, com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    int getSecondaryBefore(long arg0, int arg1) {
        // Байткод инструкций: 92
        // Числовые константы: 128
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRootElements.findPrimary, com.ibm.icu.impl.coll.CollationRootElements.getFirstSecTerForPrimary, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements, com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getTertiaryBefore(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 122
        // Числовые константы: -129, 128, -129, 65535
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationRootElements.findPrimary, com.ibm.icu.impl.coll.CollationRootElements.getFirstSecTerForPrimary и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled, com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findPrimary(long arg0) {
        // Байткод инструкций: 43
        // Числовые константы: 255, 4294967040
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationRootElements.findP, com.ibm.icu.impl.coll.CollationRootElements.isEndOfPrimaryRange
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled, com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long getPrimaryAfter(long arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 90
        // Числовые константы: 4294967040, 128, 65535, 128, 127
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRootElements.isEndOfPrimaryRange, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.Collation.incTwoBytePrimaryByOffset, com.ibm.icu.impl.coll.Collation.incThreeBytePrimaryByOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled, com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    int getSecondaryAfter(int arg0, int arg1) {
        // Байткод инструкций: 77
        // Числовые константы: 65536, 128
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationRootElements.getFirstSecTerForPrimary, com.ibm.icu.impl.coll.CollationRootElements.getSecondaryBoundary и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled, com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getTertiaryAfter(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 129
        // Числовые константы: -129, 4294967295, 65535, 128, -129
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationRootElements.getTertiaryBoundary, com.ibm.icu.impl.coll.CollationRootElements.getFirstSecTerForPrimary и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled, com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long getFirstSecTerForPrimary(int arg0) {
        // Байткод инструкций: 27
        // Числовые константы: 128, 83887360, -129, 83887360, 83887360
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int findP(long arg0) {
        // Байткод инструкций: 179
        // Числовые константы: 254, 4294967040, 2, 128, 128 и еще 4
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationRootElements.$assertionsDisabled, com.ibm.icu.impl.coll.CollationRootElements.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isEndOfPrimaryRange(long arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 128, 127
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
