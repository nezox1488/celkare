package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ComparisonChain.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ComparisonChain {

    // ========== ПОЛЯ ==========
    private static final com.google.common.collect.ComparisonChain ACTIVE;
    private static final com.google.common.collect.ComparisonChain LESS;
    private static final com.google.common.collect.ComparisonChain GREATER;

    // ========== МЕТОДЫ ==========

    private ComparisonChain() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.collect.ComparisonChain start() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ComparisonChain.ACTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.ComparisonChain compare(java.lang.Comparable arg0, java.lang.Comparable arg1);

    public abstract com.google.common.collect.ComparisonChain compare(java.lang.Object arg0, java.lang.Object arg1, java.util.Comparator arg2);

    public abstract com.google.common.collect.ComparisonChain compare(int arg0, int arg1);

    public abstract com.google.common.collect.ComparisonChain compare(long arg0, long arg1);

    public abstract com.google.common.collect.ComparisonChain compare(float arg0, float arg1);

    public abstract com.google.common.collect.ComparisonChain compare(double arg0, double arg1);

    public final com.google.common.collect.ComparisonChain compare(java.lang.Boolean arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Boolean.booleanValue, com.google.common.collect.ComparisonChain.compareFalseFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.ComparisonChain compareTrueFirst(boolean arg0, boolean arg1);

    public abstract com.google.common.collect.ComparisonChain compareFalseFirst(boolean arg0, boolean arg1);

    public abstract int result();

    ComparisonChain(com.google.common.collect.ComparisonChain$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ComparisonChain.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.ComparisonChain access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ComparisonChain.LESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ComparisonChain access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ComparisonChain.GREATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ComparisonChain access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.ComparisonChain.ACTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
