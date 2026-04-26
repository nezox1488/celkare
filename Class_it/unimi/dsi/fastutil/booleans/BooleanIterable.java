package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanIterable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BooleanIterable implements java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.booleans.BooleanIterator iterator();

    public void forEach(it.unimi.dsi.fastutil.booleans.BooleanConsumer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.booleans.BooleanIterable.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.BooleanConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.booleans.BooleanIterable.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanIterable.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
