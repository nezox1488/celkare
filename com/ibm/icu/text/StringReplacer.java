package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/StringReplacer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class StringReplacer implements com.ibm.icu.text.UnicodeReplacer {

    // ========== ПОЛЯ ==========
    private java.lang.String output;
    private int cursorPos;
    private boolean hasCursor;
    private boolean isComplex;
    private final com.ibm.icu.text.RuleBasedTransliterator$Data data;

    // ========== МЕТОДЫ ==========

    public StringReplacer(java.lang.String arg0, int arg1, com.ibm.icu.text.RuleBasedTransliterator$Data arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.StringReplacer.output, com.ibm.icu.text.StringReplacer.cursorPos, com.ibm.icu.text.StringReplacer.hasCursor, com.ibm.icu.text.StringReplacer.data, com.ibm.icu.text.StringReplacer.isComplex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringReplacer(java.lang.String arg0, com.ibm.icu.text.RuleBasedTransliterator$Data arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.StringReplacer.output, com.ibm.icu.text.StringReplacer.cursorPos, com.ibm.icu.text.StringReplacer.hasCursor, com.ibm.icu.text.StringReplacer.data, com.ibm.icu.text.StringReplacer.isComplex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int replace(com.ibm.icu.text.Replaceable arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 303
        // Строковые константы: "?", "", ""
        // Вызовы методов: com.ibm.icu.text.Replaceable.replace, java.lang.String.length, java.lang.StringBuffer.<init>, com.ibm.icu.text.Replaceable.length, com.ibm.icu.text.Replaceable.char32At и другие...
        // Доступ к полям: com.ibm.icu.text.StringReplacer.isComplex, com.ibm.icu.text.StringReplacer.output, com.ibm.icu.text.StringReplacer.cursorPos, com.ibm.icu.text.StringReplacer.data, com.ibm.icu.text.StringReplacer.hasCursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toReplacerPattern(boolean arg0) {
        // Байткод инструкций: 137
        // Строковые константы: " "
        // Вызовы методов: java.lang.StringBuffer.<init>, com.ibm.icu.impl.Utility.appendToRule, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.RuleBasedTransliterator$Data.lookupReplacer и другие...
        // Доступ к полям: com.ibm.icu.text.StringReplacer.cursorPos, com.ibm.icu.text.StringReplacer.hasCursor, com.ibm.icu.text.StringReplacer.output, com.ibm.icu.text.StringReplacer.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addReplacementSetTo(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.RuleBasedTransliterator$Data.lookupReplacer, com.ibm.icu.text.UnicodeSet.add, com.ibm.icu.text.UnicodeReplacer.addReplacementSetTo
        // Доступ к полям: com.ibm.icu.text.StringReplacer.output, com.ibm.icu.text.StringReplacer.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
