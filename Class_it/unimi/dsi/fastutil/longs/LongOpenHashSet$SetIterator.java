package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LongOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.longs.LongIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.longs.LongArrayList wrapped;
    final it.unimi.dsi.fastutil.longs.LongOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private LongOpenHashSet$SetIterator(it.unimi.dsi.fastutil.longs.LongOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.longs.LongOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 75
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.getLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 93
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashSet.mask, it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.longs.LongOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LongOpenHashSet$SetIterator(it.unimi.dsi.fastutil.longs.LongOpenHashSet arg0, it.unimi.dsi.fastutil.longs.LongOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
