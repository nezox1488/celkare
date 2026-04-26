package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteIterators$IntervalIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteIterators$IntervalIterator implements it.unimi.dsi.fastutil.bytes.ByteListIterator {

    // ========== ПОЛЯ ==========
    private final byte from;
    private final byte field8;
    byte curr;

    // ========== МЕТОДЫ ==========

    public ByteIterators$IntervalIterator(byte arg0, byte arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.from, it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte previousByte() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 6
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int skip(int arg0) {
        // Байткод инструкций: 29
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 29
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.bytes.ByteIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
