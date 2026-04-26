package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$Negated.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharMatcher$Negated extends com.google.common.base.CharMatcher {

    // ========== ПОЛЯ ==========
    final com.google.common.base.CharMatcher original;

    // ========== МЕТОДЫ ==========

    CharMatcher$Negated(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.CharMatcher.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.CharMatcher$Negated.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.base.CharMatcher.matches
        // Доступ к полям: com.google.common.base.CharMatcher$Negated.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matchesAllOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher.matchesNoneOf
        // Доступ к полям: com.google.common.base.CharMatcher$Negated.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matchesNoneOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher.matchesAllOf
        // Доступ к полям: com.google.common.base.CharMatcher$Negated.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int countIn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.length, com.google.common.base.CharMatcher.countIn
        // Доступ к полям: com.google.common.base.CharMatcher$Negated.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 65536
        // Вызовы методов: java.util.BitSet.<init>, com.google.common.base.CharMatcher.setBits, java.util.BitSet.flip, java.util.BitSet.or
        // Доступ к полям: com.google.common.base.CharMatcher$Negated.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.base.CharMatcher negate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.base.CharMatcher$Negated.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: ".negate()"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.CharMatcher$Negated.original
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
        // Вызовы методов: com.google.common.base.CharMatcher$Negated.negate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
