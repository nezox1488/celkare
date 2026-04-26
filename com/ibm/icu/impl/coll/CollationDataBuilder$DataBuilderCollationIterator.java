package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationDataBuilder$DataBuilderCollationIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CollationDataBuilder$DataBuilderCollationIterator extends com.ibm.icu.impl.coll.CollationIterator {

    // ========== ПОЛЯ ==========
    protected final com.ibm.icu.impl.coll.CollationDataBuilder builder;
    protected final com.ibm.icu.impl.coll.CollationData builderData;
    protected final int[] jamoCE32s;
    protected java.lang.CharSequence s;
    protected int pos;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CollationDataBuilder$DataBuilderCollationIterator(com.ibm.icu.impl.coll.CollationDataBuilder arg0, com.ibm.icu.impl.coll.CollationData arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.<init>, com.ibm.icu.impl.coll.CollationDataBuilder.jamoCpFromIndex, com.ibm.icu.impl.coll.Collation.makeCE32FromTagAndIndex
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.jamoCE32s, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.builder, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.builderData, com.ibm.icu.impl.coll.CollationDataBuilder.base, com.ibm.icu.impl.coll.CollationData.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int fetchCEs(java.lang.CharSequence arg0, int arg1, long[] arg2, int arg3) {
        // Байткод инструкций: 114
        // Вызовы методов: com.ibm.icu.impl.coll.UVector32.getBuffer, com.ibm.icu.impl.coll.UVector64.getBuffer, java.lang.StringBuilder.toString, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.reset, java.lang.CharSequence.length и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.builderData, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.builder, com.ibm.icu.impl.coll.CollationDataBuilder.ce32s, com.ibm.icu.impl.coll.CollationData.ce32s, com.ibm.icu.impl.coll.CollationDataBuilder.ce64s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void resetToOffset(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.reset
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextCodePoint() {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.pos, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousCodePoint() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Character.codePointBefore, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.pos, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void forwardNumCodePoints(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Character.offsetByCodePoints
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.s, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void backwardNumCodePoints(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Character.offsetByCodePoints
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.s, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getDataCE32(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.get
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.builder, com.ibm.icu.impl.coll.CollationDataBuilder.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getCE32FromBuilderData(int arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.hasCE32Tag, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.Collation.indexFromCE32, com.ibm.icu.impl.Trie2Writable.get, com.ibm.icu.impl.coll.CollationDataBuilder.getConditionalCE32ForCE32 и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.builder, com.ibm.icu.impl.coll.CollationDataBuilder.trie, com.ibm.icu.impl.coll.CollationDataBuilder$ConditionalCE32.builtCE32, com.ibm.icu.impl.coll.CollationDataBuilder$DataBuilderCollationIterator.builderData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
