package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$IsNot.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$IsNot extends com.google.common.base.CharMatcher$FastMatcher {

    // ========== ПОЛЯ ==========
    private final char match;

    // ========== МЕТОДЫ ==========

    CharMatcher$IsNot(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.CharMatcher$FastMatcher.<init>
        // Доступ к полям: com.google.common.base.CharMatcher$IsNot.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.google.common.base.CharMatcher$IsNot.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.CharMatcher.matches, com.google.common.base.CharMatcher$FastMatcher.and
        // Доступ к полям: com.google.common.base.CharMatcher$IsNot.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher method4(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.CharMatcher.matches, com.google.common.base.CharMatcher$IsNot.any
        // Доступ к полям: com.google.common.base.CharMatcher$IsNot.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 65536
        // Вызовы методов: java.util.BitSet.set
        // Доступ к полям: com.google.common.base.CharMatcher$IsNot.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.base.CharMatcher negate() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.CharMatcher$IsNot.is
        // Доступ к полям: com.google.common.base.CharMatcher$IsNot.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "CharMatcher.isNot('", "')"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.CharMatcher.access$100, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.CharMatcher$IsNot.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Predicate negate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.CharMatcher$IsNot.negate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
