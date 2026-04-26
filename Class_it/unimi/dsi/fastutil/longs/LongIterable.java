package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongIterable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface LongIterable implements java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.longs.LongIterator iterator();

    public void forEach(java.util.function.LongConsumer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.LongIterable.iterator, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, java.util.function.LongConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.LongIterable.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterable.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
