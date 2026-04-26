package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationSettings.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationSettings extends com.ibm.icu.impl.coll.SharedObject {

    // ========== ПОЛЯ ==========
    public static final int CHECK_FCD = 1;
    public static final int NUMERIC = 2;
    static final int SHIFTED = 4;
    static final int ALTERNATE_MASK = 12;
    static final int MAX_VARIABLE_SHIFT = 4;
    static final int MAX_VARIABLE_MASK = 112;
    static final int UPPER_FIRST = 256;
    public static final int CASE_FIRST = 512;
    public static final int CASE_FIRST_AND_UPPER_MASK = 768;
    public static final int CASE_LEVEL = 1024;
    public static final int BACKWARD_SECONDARY = 2048;
    static final int STRENGTH_SHIFT = 12;
    static final int STRENGTH_MASK = 61440;
    static final int MAX_VAR_SPACE = 0;
    static final int MAX_VAR_PUNCT = 1;
    static final int MAX_VAR_SYMBOL = 2;
    static final int MAX_VAR_CURRENCY = 3;
    public int options;
    public long variableTop;
    public byte[] reorderTable;
    long minHighNoReorder;
    long[] reorderRanges;
    public int[] reorderCodes;
    private static final int[] EMPTY_INT_ARRAY;
    public int fastLatinOptions;
    public char[] fastLatinPrimaries;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CollationSettings() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options, com.ibm.icu.impl.coll.CollationSettings.EMPTY_INT_ARRAY, com.ibm.icu.impl.coll.CollationSettings.reorderCodes, com.ibm.icu.impl.coll.CollationSettings.fastLatinOptions, com.ibm.icu.impl.coll.CollationSettings.fastLatinPrimaries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.coll.CollationSettings clone() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject.clone, [C.clone
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.fastLatinPrimaries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals, java.util.Arrays.equals
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options, com.ibm.icu.impl.coll.CollationSettings.variableTop, com.ibm.icu.impl.coll.CollationSettings.reorderCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 46
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options, com.ibm.icu.impl.coll.CollationSettings.variableTop, com.ibm.icu.impl.coll.CollationSettings.reorderCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void resetReordering() {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.reorderTable, com.ibm.icu.impl.coll.CollationSettings.minHighNoReorder, com.ibm.icu.impl.coll.CollationSettings.reorderRanges, com.ibm.icu.impl.coll.CollationSettings.EMPTY_INT_ARRAY, com.ibm.icu.impl.coll.CollationSettings.reorderCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void aliasReordering(com.ibm.icu.impl.coll.CollationData arg0, int[] arg1, int arg2, byte[] arg3) {
        // Байткод инструкций: 131
        // Числовые константы: 65535, 65535, 16711680, 4294901760
        // Вызовы методов: java.util.Arrays.copyOf, com.ibm.icu.impl.coll.CollationSettings.reorderTableHasSplitBytes, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationSettings.setReorderRanges, com.ibm.icu.impl.coll.CollationSettings.setReordering и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.reorderTable, com.ibm.icu.impl.coll.CollationSettings.reorderCodes, com.ibm.icu.impl.coll.CollationSettings.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.minHighNoReorder, com.ibm.icu.impl.coll.CollationSettings.reorderRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReordering(com.ibm.icu.impl.coll.CollationData arg0, int[] arg1) {
        // Байткод инструкций: 168
        // Числовые константы: 65535, 65535, 4294901760, 16711680
        // Вызовы методов: com.ibm.icu.impl.coll.CollationSettings.resetReordering, com.ibm.icu.impl.coll.UVector32.<init>, com.ibm.icu.impl.coll.CollationData.makeReorderRanges, com.ibm.icu.impl.coll.UVector32.size, com.ibm.icu.impl.coll.UVector32.getBuffer и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.minHighNoReorder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setReorderArrays(int[] arg0, int[] arg1, int arg2, int arg3, byte[] arg4) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationSettings.setReorderRanges
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.EMPTY_INT_ARRAY, com.ibm.icu.impl.coll.CollationSettings.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.reorderTable, com.ibm.icu.impl.coll.CollationSettings.reorderCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setReorderRanges(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 31
        // Числовые константы: 4294967295
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.reorderRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void copyReorderingFrom(com.ibm.icu.impl.coll.CollationSettings arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.coll.CollationSettings.hasReordering, com.ibm.icu.impl.coll.CollationSettings.resetReordering
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.minHighNoReorder, com.ibm.icu.impl.coll.CollationSettings.reorderTable, com.ibm.icu.impl.coll.CollationSettings.reorderRanges, com.ibm.icu.impl.coll.CollationSettings.reorderCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasReordering() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.reorderTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean reorderTableHasSplitBytes(byte[] arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long reorder(long arg0) {
        // Байткод инструкций: 31
        // Числовые константы: 255, 16777215
        // Вызовы методов: com.ibm.icu.impl.coll.CollationSettings.reorderEx
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.reorderTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long reorderEx(long arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 65535
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.minHighNoReorder, com.ibm.icu.impl.coll.CollationSettings.reorderRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setStrength(int arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "illegal strength value "
        // Числовые константы: -61441
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStrengthDefault(int arg0) {
        // Байткод инструкций: 13
        // Числовые константы: -61441, 61440
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int getStrength(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getStrength() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.coll.CollationSettings.getStrength
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFlag(int arg0, boolean arg1) {
        // Байткод инструкций: 20
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFlagDefault(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getFlag(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCaseFirst(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.$assertionsDisabled, com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCaseFirstDefault(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCaseFirst() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAlternateHandlingShifted(boolean arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAlternateHandlingDefault(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAlternateHandling() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setMaxVariable(int arg0, int arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "illegal maxVariable value "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxVariable() {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean isTertiaryWithCaseBits(int arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int getTertiaryMask(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 65343
        // Вызовы методов: com.ibm.icu.impl.coll.CollationSettings.isTertiaryWithCaseBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean sortsTertiaryUpperCaseFirst(int arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean dontCheckFCD() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean hasBackwardSecondary() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNumeric() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.coll.CollationSettings.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.coll.SharedObject clone() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.coll.CollationSettings.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.coll.CollationSettings.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
