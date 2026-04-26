package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.ints.IntIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.ints.IntIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public IntIterators$IteratorConcatenator(it.unimi.dsi.fastutil.ints.IntIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.IntIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterator.skip, it.unimi.dsi.fastutil.ints.IntIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.ints.IntIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
