package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/SeriesMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SeriesMatcher implements com.ibm.icu.impl.number.parse.NumberParseMatcher {

    // ========== ПОЛЯ ==========
    protected java.util.List matchers;
    protected boolean frozen;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public SeriesMatcher() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.SeriesMatcher.matchers, com.ibm.icu.impl.number.parse.SeriesMatcher.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addMatcher(com.ibm.icu.impl.number.parse.NumberParseMatcher arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: com.ibm.icu.impl.number.parse.SeriesMatcher.$assertionsDisabled, com.ibm.icu.impl.number.parse.SeriesMatcher.frozen, com.ibm.icu.impl.number.parse.SeriesMatcher.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void freeze() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.number.parse.SeriesMatcher.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.ibm.icu.impl.number.parse.SeriesMatcher.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 118
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.parse.ParsedNumber.<init>, com.ibm.icu.impl.number.parse.ParsedNumber.copyFrom, com.ibm.icu.impl.StringSegment.getOffset, java.util.List.size и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.SeriesMatcher.$assertionsDisabled, com.ibm.icu.impl.number.parse.SeriesMatcher.frozen, com.ibm.icu.impl.number.parse.SeriesMatcher.matchers, com.ibm.icu.impl.number.parse.ParsedNumber.charEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean smokeTest(com.ibm.icu.impl.StringSegment arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.List.get, com.ibm.icu.impl.number.parse.NumberParseMatcher.smokeTest
        // Доступ к полям: com.ibm.icu.impl.number.parse.SeriesMatcher.$assertionsDisabled, com.ibm.icu.impl.number.parse.SeriesMatcher.frozen, com.ibm.icu.impl.number.parse.SeriesMatcher.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void postProcess(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.List.size, java.util.List.get, com.ibm.icu.impl.number.parse.NumberParseMatcher.postProcess
        // Доступ к полям: com.ibm.icu.impl.number.parse.SeriesMatcher.$assertionsDisabled, com.ibm.icu.impl.number.parse.SeriesMatcher.frozen, com.ibm.icu.impl.number.parse.SeriesMatcher.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "<SeriesMatcher ", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.number.parse.SeriesMatcher.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
