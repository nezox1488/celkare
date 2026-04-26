package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$Is.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$Is extends com.google.common.base.CharMatcher$FastMatcher {

    // ========== ПОЛЯ ==========
    private final char match;

    // ========== МЕТОДЫ ==========

    CharMatcher$Is(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.CharMatcher$FastMatcher.<init>
        // Доступ к полям: com.google.common.base.CharMatcher$Is.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.google.common.base.CharMatcher$Is.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String replaceFrom(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.lang.String.replace
        // Доступ к полям: com.google.common.base.CharMatcher$Is.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.CharMatcher.matches, com.google.common.base.CharMatcher$Is.none
        // Доступ к полям: com.google.common.base.CharMatcher$Is.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher method4(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.CharMatcher.matches, com.google.common.base.CharMatcher$FastMatcher.or
        // Доступ к полям: com.google.common.base.CharMatcher$Is.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher negate() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.CharMatcher$Is.isNot
        // Доступ к полям: com.google.common.base.CharMatcher$Is.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.BitSet.set
        // Доступ к полям: com.google.common.base.CharMatcher$Is.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "CharMatcher.is('", "')"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.CharMatcher.access$100, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.CharMatcher$Is.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Predicate negate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.CharMatcher$Is.negate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
