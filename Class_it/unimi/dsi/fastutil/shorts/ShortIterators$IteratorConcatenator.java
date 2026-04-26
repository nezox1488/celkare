package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ShortIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.shorts.ShortIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.shorts.ShortIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public ShortIterators$IteratorConcatenator(it.unimi.dsi.fastutil.shorts.ShortIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short nextShort() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.shorts.ShortIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterator.skip, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.shorts.ShortIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
