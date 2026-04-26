package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LongOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.longs.LongIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.longs.LongArrayList wrapped;
    final it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    private LongOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.pos, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 75
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.getLong и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.c, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.mask, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.n, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LongOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet arg0, it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
