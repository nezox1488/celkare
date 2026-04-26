package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntOpenHashBigSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntOpenHashBigSet$SetIterator implements it.unimi.dsi.fastutil.ints.IntIterator {

    // ========== ПОЛЯ ==========
    int base;
    int displ;
    long last;
    long field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.ints.IntArrayList wrapped;
    final it.unimi.dsi.fastutil.ints.IntOpenHashBigSet this$0;

    // ========== МЕТОДЫ ==========

    private IntOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.ints.IntOpenHashBigSet arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet.key, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.base, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 105
        // Числовые константы: -9223372036854775808, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.getInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.c, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet.n, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void shiftKeys(long arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.get, it.unimi.dsi.fastutil.ints.IntBigArrays.set, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntArrayList.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet.key, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet.mask, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 60
        // Числовые константы: -1, -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet.n, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    IntOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.ints.IntOpenHashBigSet arg0, it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
