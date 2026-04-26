package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2CharOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Int2CharOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.ints.IntArrayList wrapped;
    final it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Int2CharOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 98
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntArrayList.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.key, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.mask, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.n, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Int2CharOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap arg0, it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
