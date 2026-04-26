package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/ContractionsAndExpansions.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ContractionsAndExpansions {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.coll.CollationData data;
    private com.ibm.icu.text.UnicodeSet contractions;
    private com.ibm.icu.text.UnicodeSet expansions;
    private com.ibm.icu.impl.coll.ContractionsAndExpansions$CESink sink;
    private boolean addPrefixes;
    private int checkTailored;
    private com.ibm.icu.text.UnicodeSet tailored;
    private com.ibm.icu.text.UnicodeSet ranges;
    private java.lang.StringBuilder unreversedPrefix;
    private java.lang.String suffix;
    private long[] ces;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ContractionsAndExpansions(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.impl.coll.ContractionsAndExpansions$CESink arg2, boolean arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.<init>, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.checkTailored, com.ibm.icu.impl.coll.ContractionsAndExpansions.tailored, com.ibm.icu.impl.coll.ContractionsAndExpansions.unreversedPrefix, com.ibm.icu.impl.coll.ContractionsAndExpansions.ces, com.ibm.icu.impl.coll.ContractionsAndExpansions.contractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forData(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: com.ibm.icu.impl.Trie2_32.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.impl.coll.ContractionsAndExpansions.enumCnERange, com.ibm.icu.text.UnicodeSet.freeze и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.base, com.ibm.icu.impl.coll.ContractionsAndExpansions.checkTailored, com.ibm.icu.impl.coll.ContractionsAndExpansions.data, com.ibm.icu.impl.coll.CollationData.trie, com.ibm.icu.impl.Trie2$Range.leadSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void enumCnERange(int arg0, int arg1, int arg2, com.ibm.icu.impl.coll.ContractionsAndExpansions arg3) {
        // Байткод инструкций: 85
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UnicodeSet.containsSome, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.set и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.checkTailored, com.ibm.icu.impl.coll.ContractionsAndExpansions.tailored, com.ibm.icu.impl.coll.ContractionsAndExpansions.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forCodePoint(com.ibm.icu.impl.coll.CollationData arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.coll.CollationData.getCE32, com.ibm.icu.impl.coll.ContractionsAndExpansions.handleCE32
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.base, com.ibm.icu.impl.coll.ContractionsAndExpansions.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleCE32(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 302
        // Строковые константы: "Unexpected CE32 tag type %d fo..."
        // Числовые константы: 4311744768
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.ceFromSimpleCE32, com.ibm.icu.impl.coll.ContractionsAndExpansions$CESink.handleCE, com.ibm.icu.impl.coll.Collation.tagFromCE32, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.sink, com.ibm.icu.impl.coll.ContractionsAndExpansions.ces, com.ibm.icu.impl.coll.ContractionsAndExpansions.unreversedPrefix, com.ibm.icu.impl.coll.ContractionsAndExpansions.data, com.ibm.icu.impl.coll.CollationData.ce32s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handlePrefixes(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.indexFromCE32, com.ibm.icu.impl.coll.CollationData.getCE32FromContexts, com.ibm.icu.impl.coll.ContractionsAndExpansions.handleCE32, com.ibm.icu.util.CharsTrie.<init>, com.ibm.icu.util.CharsTrie.iterator и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.data, com.ibm.icu.impl.coll.ContractionsAndExpansions.addPrefixes, com.ibm.icu.impl.coll.CollationData.contexts, com.ibm.icu.util.CharsTrie$Entry.chars, com.ibm.icu.impl.coll.ContractionsAndExpansions.contractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void handleContractions(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 91
        // Вызовы методов: com.ibm.icu.impl.coll.Collation.indexFromCE32, java.lang.StringBuilder.length, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationData.getCE32FromContexts, com.ibm.icu.impl.coll.Collation.isContractionCE32 и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.$assertionsDisabled, com.ibm.icu.impl.coll.ContractionsAndExpansions.unreversedPrefix, com.ibm.icu.impl.coll.ContractionsAndExpansions.data, com.ibm.icu.impl.coll.CollationData.contexts, com.ibm.icu.util.CharsTrie$Entry.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addExpansions(int arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.impl.coll.ContractionsAndExpansions.addStrings
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.unreversedPrefix, com.ibm.icu.impl.coll.ContractionsAndExpansions.suffix, com.ibm.icu.impl.coll.ContractionsAndExpansions.expansions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addStrings(int arg0, int arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.appendCodePoint, java.lang.StringBuilder.append, com.ibm.icu.text.UnicodeSet.add, java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.unreversedPrefix, com.ibm.icu.impl.coll.ContractionsAndExpansions.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setPrefix(java.lang.CharSequence arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.setLength, java.lang.StringBuilder.append, java.lang.StringBuilder.reverse
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.unreversedPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetPrefix() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuilder.setLength
        // Доступ к полям: com.ibm.icu.impl.coll.ContractionsAndExpansions.unreversedPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
