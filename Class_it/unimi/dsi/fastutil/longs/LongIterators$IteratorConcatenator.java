package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LongIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.longs.LongIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.longs.LongIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public LongIterators$IteratorConcatenator(it.unimi.dsi.fastutil.longs.LongIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.LongIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterator.skip, it.unimi.dsi.fastutil.longs.LongIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.longs.LongIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
