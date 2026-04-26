package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/PairwiseEquivalence.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class PairwiseEquivalence extends com.google.common.base.Equivalence implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    final com.google.common.base.Equivalence elementEquivalence;
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    PairwiseEquivalence(com.google.common.base.Equivalence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.base.Equivalence.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.PairwiseEquivalence.elementEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doEquivalent(java.lang.Iterable arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Equivalence.equivalent
        // Доступ к полям: com.google.common.base.PairwiseEquivalence.elementEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int doHash(java.lang.Iterable arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 78721
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.base.Equivalence.hash
        // Доступ к полям: com.google.common.base.PairwiseEquivalence.elementEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.google.common.base.PairwiseEquivalence.elementEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 6
        // Числовые константы: 1185147655
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.base.PairwiseEquivalence.elementEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: ".pairwise()"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.PairwiseEquivalence.elementEquivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int doHash(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.PairwiseEquivalence.doHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean doEquivalent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.PairwiseEquivalence.doEquivalent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
