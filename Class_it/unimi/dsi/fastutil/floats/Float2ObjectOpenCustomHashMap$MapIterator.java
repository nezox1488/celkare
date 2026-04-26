package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2ObjectOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Float2ObjectOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.floats.FloatArrayList wrapped;
    final it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Float2ObjectOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 99
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatArrayList.getFloat, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 111
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.FloatArrayList.<init>, it.unimi.dsi.fastutil.floats.FloatArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.mask, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.floats.FloatArrayList.getFloat, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Float2ObjectOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap arg0, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
