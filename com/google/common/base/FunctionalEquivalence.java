package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/FunctionalEquivalence.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class FunctionalEquivalence extends com.google.common.base.Equivalence implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private final com.google.common.base.Function function;
    private final com.google.common.base.Equivalence resultEquivalence;

    // ========== МЕТОДЫ ==========

    FunctionalEquivalence(com.google.common.base.Function arg0, com.google.common.base.Equivalence arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Equivalence.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.FunctionalEquivalence.function, com.google.common.base.FunctionalEquivalence.resultEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doEquivalent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Function.apply, com.google.common.base.Equivalence.equivalent
        // Доступ к полям: com.google.common.base.FunctionalEquivalence.resultEquivalence, com.google.common.base.FunctionalEquivalence.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int doHash(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Function.apply, com.google.common.base.Equivalence.hash
        // Доступ к полям: com.google.common.base.FunctionalEquivalence.resultEquivalence, com.google.common.base.FunctionalEquivalence.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.base.Function.equals, java.lang.Object.equals
        // Доступ к полям: com.google.common.base.FunctionalEquivalence.function, com.google.common.base.FunctionalEquivalence.resultEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.base.FunctionalEquivalence.function, com.google.common.base.FunctionalEquivalence.resultEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: ".onResultOf(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.FunctionalEquivalence.resultEquivalence, com.google.common.base.FunctionalEquivalence.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
