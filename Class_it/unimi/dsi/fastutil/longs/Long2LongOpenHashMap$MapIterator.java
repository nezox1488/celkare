package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2LongOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Long2LongOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.longs.LongArrayList wrapped;
    final it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Long2LongOpenHashMap$MapIterator(it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 94
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Long2LongOpenHashMap$MapIterator(it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap arg0, it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
