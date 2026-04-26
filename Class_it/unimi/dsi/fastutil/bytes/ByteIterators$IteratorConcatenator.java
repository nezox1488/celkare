package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.bytes.ByteIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.bytes.ByteIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public ByteIterators$IteratorConcatenator(it.unimi.dsi.fastutil.bytes.ByteIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterator.skip, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.bytes.ByteIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
