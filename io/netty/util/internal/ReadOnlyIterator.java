package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/ReadOnlyIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ReadOnlyIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final java.util.Iterator iterator;

    // ========== МЕТОДЫ ==========

    public ReadOnlyIterator(java.util.Iterator arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "iterator"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.util.internal.ReadOnlyIterator.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: io.netty.util.internal.ReadOnlyIterator.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Iterator.next
        // Доступ к полям: io.netty.util.internal.ReadOnlyIterator.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "read-only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
