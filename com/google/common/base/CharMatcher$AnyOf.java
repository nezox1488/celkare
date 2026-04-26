package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$AnyOf.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$AnyOf extends com.google.common.base.CharMatcher {

    // ========== ПОЛЯ ==========
    private final char[] chars;

    // ========== МЕТОДЫ ==========

    public CharMatcher$AnyOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.CharMatcher.<init>, java.lang.CharSequence.toString, java.lang.String.toCharArray, java.util.Arrays.sort
        // Доступ к полям: com.google.common.base.CharMatcher$AnyOf.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Arrays.binarySearch
        // Доступ к полям: com.google.common.base.CharMatcher$AnyOf.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.BitSet.set
        // Доступ к полям: com.google.common.base.CharMatcher$AnyOf.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: "CharMatcher.anyOf("", "")"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.base.CharMatcher.access$100, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.CharMatcher$AnyOf.chars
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
