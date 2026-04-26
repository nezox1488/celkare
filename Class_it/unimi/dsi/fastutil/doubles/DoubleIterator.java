package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface DoubleIterator implements java.util.PrimitiveIterator$OfDouble {

    // ========== МЕТОДЫ ==========

    public abstract double nextDouble();

    public java.lang.Double next() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachRemaining(java.util.function.Consumer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.DoubleIterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
