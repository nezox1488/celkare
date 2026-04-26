package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$InRange.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$InRange extends com.google.common.base.CharMatcher$FastMatcher {

    // ========== ПОЛЯ ==========
    private final char startInclusive;
    private final char endInclusive;

    // ========== МЕТОДЫ ==========

    CharMatcher$InRange(char arg0, char arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.CharMatcher$FastMatcher.<init>, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.base.CharMatcher$InRange.startInclusive, com.google.common.base.CharMatcher$InRange.endInclusive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.google.common.base.CharMatcher$InRange.startInclusive, com.google.common.base.CharMatcher$InRange.endInclusive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.BitSet.set
        // Доступ к полям: com.google.common.base.CharMatcher$InRange.startInclusive, com.google.common.base.CharMatcher$InRange.endInclusive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 19
        // Строковые константы: "CharMatcher.inRange('", "', '", "')"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.CharMatcher.access$100, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.CharMatcher$InRange.startInclusive, com.google.common.base.CharMatcher$InRange.endInclusive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
