package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$Or.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$Or extends com.google.common.base.CharMatcher {

    // ========== ПОЛЯ ==========
    final com.google.common.base.CharMatcher first;
    final com.google.common.base.CharMatcher second;

    // ========== МЕТОДЫ ==========

    CharMatcher$Or(com.google.common.base.CharMatcher arg0, com.google.common.base.CharMatcher arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.CharMatcher.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.CharMatcher$Or.first, com.google.common.base.CharMatcher$Or.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.CharMatcher.setBits
        // Доступ к полям: com.google.common.base.CharMatcher$Or.first, com.google.common.base.CharMatcher$Or.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.CharMatcher.matches
        // Доступ к полям: com.google.common.base.CharMatcher$Or.first, com.google.common.base.CharMatcher$Or.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "CharMatcher.or(", ", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.CharMatcher$Or.first, com.google.common.base.CharMatcher$Or.second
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
