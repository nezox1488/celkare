package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/TailoredSet.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class TailoredSet {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.coll.CollationData data;
    private com.ibm.icu.impl.coll.CollationData baseData;
    private com.ibm.icu.text.UnicodeSet tailored;
    private java.lang.StringBuilder unreversedPrefix;
    private java.lang.String suffix;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public TailoredSet(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.TailoredSet.unreversedPrefix, com.ibm.icu.impl.coll.TailoredSet.tailored
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forData(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.Trie2_32.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.impl.coll.TailoredSet.enumTailoredRange
        // Доступ к полям: com.ibm.icu.impl.coll.TailoredSet.data, com.ibm.icu.impl.coll.CollationData.base, com.ibm.icu.impl.coll.TailoredSet.baseData, com.ibm.icu.impl.coll.TailoredSet.$assertionsDisabled, com.ibm.icu.impl.coll.CollationData.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void enumTailoredRange(int arg0, int arg1, int arg2, com.ibm.icu.impl.coll.TailoredSet arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.coll.TailoredSet.handleCE32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleCE32(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.Collation.isSpecialCE32, com.ibm.icu.impl.coll.CollationData.getIndirectCE32, com.ibm.icu.impl.coll.CollationData.getCE32, com.ibm.icu.impl.coll.CollationData.getFinalCE32 и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.TailoredSet.$assertionsDisabled, com.ibm.icu.impl.coll.TailoredSet.data, com.ibm.icu.impl.coll.TailoredSet.baseData, com.ibm.icu.impl.coll.TailoredSet.tailored
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void compare(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 451
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.isPrefixCE32, com.ibm.icu.impl.coll.Collation.indexFromCE32, com.ibm.icu.impl.coll.CollationData.getCE32FromContexts, com.ibm.icu.impl.coll.CollationData.getFinalCE32, com.ibm.icu.impl.coll.TailoredSet.comparePrefixes и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.TailoredSet.data, com.ibm.icu.impl.coll.TailoredSet.baseData, com.ibm.icu.impl.coll.CollationData.contexts, com.ibm.icu.impl.coll.TailoredSet.$assertionsDisabled, com.ibm.icu.impl.coll.CollationData.ces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void comparePrefixes(int arg0, java.lang.CharSequence arg1, int arg2, java.lang.CharSequence arg3, int arg4) {
        // Байткод инструкций: 163
        // Строковые константы: "?"
        // Вызовы методов: com.ibm.icu.util.CharsTrie.<init>, com.ibm.icu.util.CharsTrie.iterator, com.ibm.icu.util.CharsTrie$Iterator.hasNext, com.ibm.icu.util.CharsTrie$Iterator.next, java.lang.CharSequence.toString и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Entry.chars, com.ibm.icu.impl.coll.TailoredSet.$assertionsDisabled, com.ibm.icu.impl.coll.TailoredSet.data, com.ibm.icu.util.CharsTrie$Entry.value, com.ibm.icu.impl.coll.TailoredSet.baseData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void compareContractions(int arg0, java.lang.CharSequence arg1, int arg2, java.lang.CharSequence arg3, int arg4) {
        // Байткод инструкций: 126
        // Строковые константы: "??"
        // Вызовы методов: com.ibm.icu.util.CharsTrie.<init>, com.ibm.icu.util.CharsTrie.iterator, com.ibm.icu.util.CharsTrie$Iterator.hasNext, com.ibm.icu.util.CharsTrie$Iterator.next, java.lang.CharSequence.toString и другие...
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Entry.chars, com.ibm.icu.impl.coll.TailoredSet.suffix, com.ibm.icu.util.CharsTrie$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addPrefixes(com.ibm.icu.impl.coll.CollationData arg0, int arg1, java.lang.CharSequence arg2, int arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.CharsTrie.<init>, com.ibm.icu.util.CharsTrie.iterator, com.ibm.icu.util.CharsTrie$Iterator.hasNext, com.ibm.icu.util.CharsTrie$Iterator.next, com.ibm.icu.impl.coll.TailoredSet.addPrefix
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Entry.chars, com.ibm.icu.util.CharsTrie$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addPrefix(com.ibm.icu.impl.coll.CollationData arg0, java.lang.CharSequence arg1, int arg2, int arg3) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.impl.coll.TailoredSet.setPrefix, com.ibm.icu.impl.coll.CollationData.getFinalCE32, com.ibm.icu.impl.coll.Collation.isContractionCE32, com.ibm.icu.impl.coll.Collation.indexFromCE32, com.ibm.icu.impl.coll.TailoredSet.addContractions
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.contexts, com.ibm.icu.impl.coll.TailoredSet.tailored, com.ibm.icu.impl.coll.TailoredSet.unreversedPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addContractions(int arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.CharsTrie.<init>, com.ibm.icu.util.CharsTrie.iterator, com.ibm.icu.util.CharsTrie$Iterator.hasNext, com.ibm.icu.util.CharsTrie$Iterator.next, com.ibm.icu.impl.coll.TailoredSet.addSuffix
        // Доступ к полям: com.ibm.icu.util.CharsTrie$Entry.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addSuffix(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.appendCodePoint, java.lang.StringBuilder.append, com.ibm.icu.text.UnicodeSet.add
        // Доступ к полям: com.ibm.icu.impl.coll.TailoredSet.tailored, com.ibm.icu.impl.coll.TailoredSet.unreversedPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void add(int arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.text.UnicodeSet.add, java.lang.StringBuilder.<init>, java.lang.StringBuilder.appendCodePoint, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.impl.coll.TailoredSet.unreversedPrefix, com.ibm.icu.impl.coll.TailoredSet.suffix, com.ibm.icu.impl.coll.TailoredSet.tailored
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setPrefix(java.lang.CharSequence arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.setLength, java.lang.StringBuilder.append, java.lang.StringBuilder.reverse
        // Доступ к полям: com.ibm.icu.impl.coll.TailoredSet.unreversedPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetPrefix() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuilder.setLength
        // Доступ к полям: com.ibm.icu.impl.coll.TailoredSet.unreversedPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
