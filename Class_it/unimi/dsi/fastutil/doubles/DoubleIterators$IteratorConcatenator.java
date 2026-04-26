package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.doubles.DoubleIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.doubles.DoubleIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public DoubleIterators$IteratorConcatenator(it.unimi.dsi.fastutil.doubles.DoubleIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterator.skip, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.doubles.DoubleIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
