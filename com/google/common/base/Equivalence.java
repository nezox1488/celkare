package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Equivalence.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Equivalence implements java.util.function.BiPredicate {

    // ========== МЕТОДЫ ==========

    protected Equivalence() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean equivalent(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.base.Equivalence.doEquivalent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean test(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Equivalence.equivalent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean doEquivalent(java.lang.Object arg0, java.lang.Object arg1);

    public final int hash(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Equivalence.doHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract int doHash(java.lang.Object arg0);

    public final com.google.common.base.Equivalence onResultOf(com.google.common.base.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.FunctionalEquivalence.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.base.Equivalence$Wrapper wrap(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Equivalence$Wrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.base.Equivalence pairwise() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.PairwiseEquivalence.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.base.Predicate equivalentTo(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Equivalence$EquivalentToPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Equivalence equals() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Equivalence$Equals.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Equivalence identity() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Equivalence$Identity.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
