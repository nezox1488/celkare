package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Predicates$ContainsPatternPredicate.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Predicates$ContainsPatternPredicate implements com.google.common.base.Predicate, java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.base.CommonPattern pattern;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Predicates$ContainsPatternPredicate(com.google.common.base.CommonPattern arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.Predicates$ContainsPatternPredicate.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean apply(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.CommonPattern.matcher, com.google.common.base.CommonMatcher.find
        // Доступ к полям: com.google.common.base.Predicates$ContainsPatternPredicate.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.base.CommonPattern.pattern, com.google.common.base.CommonPattern.flags, java.lang.Integer.valueOf, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.base.Predicates$ContainsPatternPredicate.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.CommonPattern.pattern, com.google.common.base.Objects.equal, com.google.common.base.CommonPattern.flags
        // Доступ к полям: com.google.common.base.Predicates$ContainsPatternPredicate.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "pattern", "pattern.flags", "Predicates.contains(" и еще 1
        // Вызовы методов: com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.CommonPattern.pattern, com.google.common.base.MoreObjects$ToStringHelper.add, com.google.common.base.CommonPattern.flags, com.google.common.base.MoreObjects$ToStringHelper.toString
        // Доступ к полям: com.google.common.base.Predicates$ContainsPatternPredicate.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean apply(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Predicates$ContainsPatternPredicate.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
