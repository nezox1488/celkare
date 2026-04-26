package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2BooleanOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Long2BooleanOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.longs.LongArrayList wrapped;
    final it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Long2BooleanOpenHashMap$MapIterator(it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 94
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongArrayList.<init>, it.unimi.dsi.fastutil.longs.LongArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.key, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.mask, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.longs.LongArrayList.getLong, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.n, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Long2BooleanOpenHashMap$MapIterator(it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap arg0, it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
