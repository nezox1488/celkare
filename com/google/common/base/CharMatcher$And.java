package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$And.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$And extends com.google.common.base.CharMatcher {

    // ========== ПОЛЯ ==========
    final com.google.common.base.CharMatcher first;
    final com.google.common.base.CharMatcher second;

    // ========== МЕТОДЫ ==========

    CharMatcher$And(com.google.common.base.CharMatcher arg0, com.google.common.base.CharMatcher arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.CharMatcher.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.CharMatcher$And.first, com.google.common.base.CharMatcher$And.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.CharMatcher.matches
        // Доступ к полям: com.google.common.base.CharMatcher$And.first, com.google.common.base.CharMatcher$And.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.BitSet.<init>, com.google.common.base.CharMatcher.setBits, java.util.BitSet.and, java.util.BitSet.or
        // Доступ к полям: com.google.common.base.CharMatcher$And.first, com.google.common.base.CharMatcher$And.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "CharMatcher.and(", ", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.CharMatcher$And.first, com.google.common.base.CharMatcher$And.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean apply(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.function.Predicate negate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.CharMatcher.negate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
