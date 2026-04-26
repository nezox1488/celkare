package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CompoundTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class CompoundTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.Transliterator[] trans;
    private int numAnonymousRBTs;

    // ========== МЕТОДЫ ==========

    CompoundTransliterator(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.CompoundTransliterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CompoundTransliterator(java.util.List arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>, com.ibm.icu.text.CompoundTransliterator.init
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.numAnonymousRBTs, com.ibm.icu.text.CompoundTransliterator.trans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CompoundTransliterator(java.lang.String arg0, com.ibm.icu.text.UnicodeFilter arg1, com.ibm.icu.text.Transliterator[] arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.numAnonymousRBTs, com.ibm.icu.text.CompoundTransliterator.trans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(java.util.List arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 77
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.Transliterator.getID и другие...
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.trans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.trans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.Transliterator getTransliterator(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.trans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void _smartAppend(java.lang.StringBuilder arg0, char arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.charAt, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toRules(boolean arg0) {
        // Байткод инструкций: 114
        // Строковые константы: "::", "%Pass", "%Pass" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.CompoundTransliterator.getFilter, java.lang.StringBuilder.append, com.ibm.icu.text.UnicodeFilter.toPattern, com.ibm.icu.text.Transliterator.getID и другие...
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.numAnonymousRBTs, com.ibm.icu.text.CompoundTransliterator.trans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.text.CompoundTransliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.clear, com.ibm.icu.text.Transliterator.addSourceTargetSet, com.ibm.icu.text.UnicodeSet.addAll
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.trans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 99
        // Строковые константы: "ERROR: Incomplete non-incremen..."
        // Вызовы методов: com.ibm.icu.text.Transliterator.filteredTransliterate, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.Transliterator.getID, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.trans, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.Transliterator$Position.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computeMaximumContextLength() {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.text.Transliterator.getMaximumContextLength, com.ibm.icu.text.CompoundTransliterator.setMaximumContextLength
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.trans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.Transliterator safeClone() {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.CompoundTransliterator.getFilter, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.CompoundTransliterator.getID, com.ibm.icu.text.CompoundTransliterator.<init>
        // Доступ к полям: com.ibm.icu.text.CompoundTransliterator.trans, com.ibm.icu.text.CompoundTransliterator.numAnonymousRBTs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
