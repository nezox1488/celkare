package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2CharOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Float2CharOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.floats.FloatArrayList wrapped;
    final it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Float2CharOpenHashMap$MapIterator(it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 94
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatArrayList.getFloat, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.FloatArrayList.<init>, it.unimi.dsi.fastutil.floats.FloatArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.key, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.mask, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.floats.FloatArrayList.getFloat, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.n, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Float2CharOpenHashMap$MapIterator(it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap arg0, it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
