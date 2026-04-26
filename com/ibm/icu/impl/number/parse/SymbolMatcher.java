package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/SymbolMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class SymbolMatcher implements com.ibm.icu.impl.number.parse.NumberParseMatcher {

    // ========== ПОЛЯ ==========
    protected final java.lang.String string;
    protected final com.ibm.icu.text.UnicodeSet uniSet;

    // ========== МЕТОДЫ ==========

    protected SymbolMatcher(java.lang.String arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.SymbolMatcher.string, com.ibm.icu.impl.number.parse.SymbolMatcher.uniSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SymbolMatcher(com.ibm.icu.impl.StaticUnicodeSets$Key arg0) {
        // Байткод инструкций: 10
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.StaticUnicodeSets.get
        // Доступ к полям: com.ibm.icu.impl.number.parse.SymbolMatcher.string, com.ibm.icu.impl.number.parse.SymbolMatcher.uniSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.UnicodeSet getSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.parse.SymbolMatcher.uniSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: com.ibm.icu.impl.number.parse.SymbolMatcher.isDisabled, java.lang.String.isEmpty, com.ibm.icu.impl.StringSegment.getCommonPrefixLength, java.lang.String.length, com.ibm.icu.impl.StringSegment.adjustOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.SymbolMatcher.string, com.ibm.icu.impl.number.parse.SymbolMatcher.uniSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean smokeTest(com.ibm.icu.impl.StringSegment arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.StringSegment.startsWith
        // Доступ к полям: com.ibm.icu.impl.number.parse.SymbolMatcher.uniSet, com.ibm.icu.impl.number.parse.SymbolMatcher.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void postProcess(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean isDisabled(com.ibm.icu.impl.number.parse.ParsedNumber arg0);

    protected abstract void accept(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1);

}
