package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface FloatIterator implements java.util.Iterator {

    // ========== МЕТОДЫ ==========

    public abstract float nextFloat();

    public java.lang.Float next() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, java.lang.Float.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(it.unimi.dsi.fastutil.floats.FloatConsumer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.FloatIterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
