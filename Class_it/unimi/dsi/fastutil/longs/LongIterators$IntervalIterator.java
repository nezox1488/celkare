package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongIterators$IntervalIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LongIterators$IntervalIterator implements it.unimi.dsi.fastutil.longs.LongBidirectionalIterator {

    // ========== ПОЛЯ ==========
    private final long from;
    private final long field8;
    long curr;

    // ========== МЕТОДЫ ==========

    public LongIterators$IntervalIterator(long arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.from, it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousLong() {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int skip(int arg0) {
        // Байткод инструкций: 32
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 32
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.longs.LongIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
