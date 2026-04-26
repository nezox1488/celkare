package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2ByteOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Short2ByteOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.shorts.ShortArrayList wrapped;
    final it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Short2ByteOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 98
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortArrayList.getShort, it.unimi.dsi.fastutil.shorts.ShortHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, it.unimi.dsi.fastutil.shorts.ShortArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.shorts.ShortArrayList.getShort, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Short2ByteOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap arg0, it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
