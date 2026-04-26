package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationFastLatinBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CollationFastLatinBuilder {

    // ========== ПОЛЯ ==========
    private static final int NUM_SPECIAL_GROUPS = 4;
    private static final long CONTRACTION_FLAG = 2147483648;
    private long ce0;
    private long ce1;
    private long[][] charCEs;
    private com.ibm.icu.impl.coll.UVector64 contractionCEs;
    private com.ibm.icu.impl.coll.UVector64 uniqueCEs;
    private char[] miniCEs;
    long[] lastSpecialPrimaries;
    private long firstDigitPrimary;
    private long firstLatinPrimary;
    private long lastLatinPrimary;
    private long firstShortPrimary;
    private boolean shortPrimaryOverflow;
    private java.lang.StringBuilder result;
    private int headerLength;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static final int compareInt64AsUnsigned(long arg0, long arg1) {
        // Байткод инструкций: 24
        // Числовые константы: -9223372036854775808, -9223372036854775808
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int binarySearch(long[] arg0, int arg1, long arg2) {
        // Байткод инструкций: 56
        // Числовые константы: 2
        // Вызовы методов: com.ibm.icu.impl.coll.CollationFastLatinBuilder.compareInt64AsUnsigned и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    CollationFastLatinBuilder() {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.coll.UVector64.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.charCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.lastSpecialPrimaries, com.ibm.icu.impl.coll.CollationFastLatinBuilder.result, com.ibm.icu.impl.coll.CollationFastLatinBuilder.ce0, com.ibm.icu.impl.coll.CollationFastLatinBuilder.ce1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean forData(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "attempt to reuse a CollationFa..."
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.IllegalStateException.<init>, com.ibm.icu.impl.coll.CollationFastLatinBuilder.loadGroups, com.ibm.icu.impl.coll.CollationFastLatinBuilder.getCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.encodeUniqueCEs и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.result, com.ibm.icu.impl.coll.CollationFastLatinBuilder.firstDigitPrimary, com.ibm.icu.impl.coll.CollationFastLatinBuilder.firstShortPrimary, com.ibm.icu.impl.coll.CollationFastLatinBuilder.shortPrimaryOverflow, com.ibm.icu.impl.coll.CollationFastLatinBuilder.firstLatinPrimary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    char[] getHeader() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.getChars
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.headerLength, com.ibm.icu.impl.coll.CollationFastLatinBuilder.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    char[] getTable() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.getChars
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.result, com.ibm.icu.impl.coll.CollationFastLatinBuilder.headerLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean loadGroups(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.StringBuilder.append, com.ibm.icu.impl.coll.CollationData.getLastPrimaryForGroup, com.ibm.icu.impl.coll.CollationData.getFirstPrimaryForGroup и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.headerLength, com.ibm.icu.impl.coll.CollationFastLatinBuilder.result, com.ibm.icu.impl.coll.CollationFastLatinBuilder.lastSpecialPrimaries, com.ibm.icu.impl.coll.CollationFastLatinBuilder.firstDigitPrimary, com.ibm.icu.impl.coll.CollationFastLatinBuilder.firstLatinPrimary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean inSameGroup(long arg0, long arg1) {
        // Байткод инструкций: 100
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.firstShortPrimary, com.ibm.icu.impl.coll.CollationFastLatinBuilder.lastSpecialPrimaries, com.ibm.icu.impl.coll.CollationFastLatinBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void resetCEs() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.coll.UVector64.removeAllElements, java.lang.StringBuilder.setLength
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.contractionCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.uniqueCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.shortPrimaryOverflow, com.ibm.icu.impl.coll.CollationFastLatinBuilder.result, com.ibm.icu.impl.coll.CollationFastLatinBuilder.headerLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getCEs(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 141
        // Числовые константы: 4311744768, 6442450944, 511
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getCE32, com.ibm.icu.impl.coll.CollationFastLatinBuilder.getCEsFromCE32, com.ibm.icu.impl.coll.CollationFastLatinBuilder.addUniqueCE, com.ibm.icu.impl.coll.CollationFastLatinBuilder.isContractionCharCE, com.ibm.icu.impl.coll.UVector64.isEmpty и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.base, com.ibm.icu.impl.coll.CollationFastLatinBuilder.charCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.ce0, com.ibm.icu.impl.coll.CollationFastLatinBuilder.ce1, com.ibm.icu.impl.coll.CollationFastLatinBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean getCEsFromCE32(com.ibm.icu.impl.coll.CollationData arg0, int arg1, int arg2) {
        // Байткод инструкций: 276
        // Числовые константы: 83886080, 83886080, 192
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getFinalCE32, com.ibm.icu.impl.coll.Collation.isSimpleOrLongCE32, com.ibm.icu.impl.coll.Collation.ceFromCE32, com.ibm.icu.impl.coll.Collation.tagFromCE32, com.ibm.icu.impl.coll.Collation.latinCE0FromCE32 и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.ce1, com.ibm.icu.impl.coll.CollationFastLatinBuilder.ce0, com.ibm.icu.impl.coll.CollationData.ce32s, com.ibm.icu.impl.coll.CollationData.ces, com.ibm.icu.impl.coll.CollationFastLatinBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean getCEsFromContractionCE32(com.ibm.icu.impl.coll.CollationData arg0, int arg1) {
        // Байткод инструкций: 147
        // Числовые константы: 4311744768, 4311744768, 4311744768, 6442450944
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.indexFromCE32, com.ibm.icu.impl.coll.CollationData.getCE32FromContexts, com.ibm.icu.impl.coll.Collation.isContractionCE32, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.UVector64.size и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationFastLatinBuilder.contractionCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.ce0, com.ibm.icu.impl.coll.CollationFastLatinBuilder.ce1, com.ibm.icu.impl.coll.CollationData.contexts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void addContractionEntry(int arg0, long arg1, long arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.coll.UVector64.addElement, com.ibm.icu.impl.coll.CollationFastLatinBuilder.addUniqueCE
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.contractionCEs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addUniqueCE(long arg0) {
        // Байткод инструкций: 37
        // Числовые константы: -49153
        // Вызовы методов: com.ibm.icu.impl.coll.UVector64.getBuffer, com.ibm.icu.impl.coll.UVector64.size, com.ibm.icu.impl.coll.CollationFastLatinBuilder.binarySearch, com.ibm.icu.impl.coll.UVector64.insertElementAt
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.uniqueCEs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getMiniCE(long arg0) {
        // Байткод инструкций: 27
        // Числовые константы: -49153
        // Вызовы методов: com.ibm.icu.impl.coll.UVector64.getBuffer, com.ibm.icu.impl.coll.UVector64.size, com.ibm.icu.impl.coll.CollationFastLatinBuilder.binarySearch, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.uniqueCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationFastLatinBuilder.miniCEs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void encodeUniqueCEs() {
        // Байткод инструкций: 317
        // Числовые константы: 4294967295, 63488, 49152
        // Вызовы методов: com.ibm.icu.impl.coll.UVector64.size, com.ibm.icu.impl.coll.UVector64.elementAti, java.lang.AssertionError.<init>, java.lang.StringBuilder.setCharAt и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.uniqueCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.miniCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.lastSpecialPrimaries, com.ibm.icu.impl.coll.CollationFastLatinBuilder.$assertionsDisabled, com.ibm.icu.impl.coll.CollationFastLatinBuilder.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeCharCEs() {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.append, com.ibm.icu.impl.coll.CollationFastLatinBuilder.isContractionCharCE, com.ibm.icu.impl.coll.CollationFastLatinBuilder.encodeTwoCEs, java.lang.StringBuilder.setCharAt и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.result, com.ibm.icu.impl.coll.CollationFastLatinBuilder.charCEs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeContractions() {
        // Байткод инструкций: 174
        // Числовые константы: 2147483647, 511, 512, 1024, 1536
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.impl.coll.CollationFastLatinBuilder.isContractionCharCE, java.lang.StringBuilder.setCharAt, com.ibm.icu.impl.coll.UVector64.elementAti, com.ibm.icu.impl.coll.CollationFastLatinBuilder.encodeTwoCEs и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.headerLength, com.ibm.icu.impl.coll.CollationFastLatinBuilder.result, com.ibm.icu.impl.coll.CollationFastLatinBuilder.charCEs, com.ibm.icu.impl.coll.CollationFastLatinBuilder.contractionCEs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int encodeTwoCEs(long arg0, long arg1) {
        // Байткод инструкций: 129
        // Числовые константы: 4311744768, 49152, 49152
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationFastLatinBuilder.getMiniCE и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationFastLatinBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isContractionCharCE(long arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 4311744768
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
