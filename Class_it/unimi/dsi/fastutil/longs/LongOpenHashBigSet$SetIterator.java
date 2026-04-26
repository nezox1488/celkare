package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongOpenHashBigSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LongOpenHashBigSet$SetIterator implements it.unimi.dsi.fastutil.longs.LongIterator {

    // ========== ПОЛЯ ==========
    int base;
    int displ;
    long last;
    long field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.longs.LongArrayList wrapped;
    final it.unimi.dsi.fastutil.longs.LongOpenHashBigSet this$0;

    // ========== МЕТОДЫ ==========

    private LongOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.longs.LongOpenHashBigSet arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.base, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 107
        // Числовые константы: -9223372036854775808, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.getLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.c, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final void shiftKeys(long arg0) {
        // Байткод инструкций: 97
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongBigArrays.set, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.mask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 60
        // Числовые константы: -1, -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LongOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.longs.LongOpenHashBigSet arg0, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
