package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2ShortOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Long2ShortOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.longs.LongArrayList wrapped;
    final it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Long2ShortOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 100
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.key, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.mask, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.n, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Long2ShortOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap arg0, it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
