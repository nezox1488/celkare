package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FloatIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.floats.FloatIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.floats.FloatIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public FloatIterators$IteratorConcatenator(it.unimi.dsi.fastutil.floats.FloatIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float nextFloat() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.floats.FloatIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterator.skip, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.floats.FloatIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
