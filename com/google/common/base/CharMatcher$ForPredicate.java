package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$ForPredicate.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$ForPredicate extends com.google.common.base.CharMatcher {

    // ========== ПОЛЯ ==========
    private final com.google.common.base.Predicate predicate;

    // ========== МЕТОДЫ ==========

    CharMatcher$ForPredicate(com.google.common.base.Predicate arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.CharMatcher.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.CharMatcher$ForPredicate.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Character.valueOf, com.google.common.base.Predicate.apply
        // Доступ к полям: com.google.common.base.CharMatcher$ForPredicate.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean apply(java.lang.Character arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Predicate.apply
        // Доступ к полям: com.google.common.base.CharMatcher$ForPredicate.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "CharMatcher.forPredicate(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.CharMatcher$ForPredicate.predicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean apply(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.CharMatcher$ForPredicate.apply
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
