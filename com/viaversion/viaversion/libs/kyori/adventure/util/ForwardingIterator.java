package com.viaversion.viaversion.libs.kyori.adventure.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/util/ForwardingIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ForwardingIterator implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private final java.util.function.Supplier iterator;
    private final java.util.function.Supplier spliterator;

    // ========== МЕТОДЫ ==========

    public ForwardingIterator(java.util.function.Supplier arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "iterator", "spliterator"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.ForwardingIterator.iterator, com.viaversion.viaversion.libs.kyori.adventure.util.ForwardingIterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Supplier.get
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.ForwardingIterator.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Supplier.get
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.util.ForwardingIterator.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
