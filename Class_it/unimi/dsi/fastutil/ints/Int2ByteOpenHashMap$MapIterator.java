package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2ByteOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Int2ByteOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.ints.IntArrayList wrapped;
    final it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Int2ByteOpenHashMap$MapIterator(it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.n, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 90
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.n, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntArrayList.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.key, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.mask, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.n, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Int2ByteOpenHashMap$MapIterator(it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap arg0, it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
