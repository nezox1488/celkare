package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/DiscreteDomain.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class DiscreteDomain {

    // ========== МЕТОДЫ ==========

    public static com.google.common.collect.DiscreteDomain integers() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.DiscreteDomain$IntegerDomain.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.DiscreteDomain longs() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.DiscreteDomain$LongDomain.access$100
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.DiscreteDomain bigIntegers() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.collect.DiscreteDomain$BigIntegerDomain.access$200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected DiscreteDomain() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Comparable next(java.lang.Comparable arg0);

    public abstract java.lang.Comparable previous(java.lang.Comparable arg0);

    public abstract long distance(java.lang.Comparable arg0, java.lang.Comparable arg1);

    public java.lang.Comparable minValue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Comparable maxValue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
