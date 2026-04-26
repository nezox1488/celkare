package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class BooleanIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.booleans.BooleanIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.booleans.BooleanIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public BooleanIterators$IteratorConcatenator(it.unimi.dsi.fastutil.booleans.BooleanIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean nextBoolean() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.booleans.BooleanIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanIterator.skip, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.booleans.BooleanIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
