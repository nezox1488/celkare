package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableCollection$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ImmutableCollection$Builder {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_INITIAL_CAPACITY = 4;

    // ========== МЕТОДЫ ==========

    static int expandedCapacity(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "cannot store more than MAX_VAL..."
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.Integer.highestOneBit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    ImmutableCollection$Builder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.google.common.collect.ImmutableCollection$Builder add(java.lang.Object arg0);

    public com.google.common.collect.ImmutableCollection$Builder add(java.lang.Object[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.ImmutableCollection$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection$Builder addAll(java.lang.Iterable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.ImmutableCollection$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableCollection$Builder addAll(java.util.Iterator arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.ImmutableCollection$Builder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.google.common.collect.ImmutableCollection build();

}
