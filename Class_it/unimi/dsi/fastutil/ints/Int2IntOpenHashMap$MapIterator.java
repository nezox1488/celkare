package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2IntOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Int2IntOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.ints.IntArrayList wrapped;
    final it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Int2IntOpenHashMap$MapIterator(it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 90
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntArrayList.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.key, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.mask, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.n, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Int2IntOpenHashMap$MapIterator(it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap arg0, it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
