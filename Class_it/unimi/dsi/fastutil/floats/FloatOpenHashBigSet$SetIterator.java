package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatOpenHashBigSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FloatOpenHashBigSet$SetIterator implements it.unimi.dsi.fastutil.floats.FloatIterator {

    // ========== ПОЛЯ ==========
    int base;
    int displ;
    long last;
    long field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.floats.FloatArrayList wrapped;
    final it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet this$0;

    // ========== МЕТОДЫ ==========

    private FloatOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.base, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float nextFloat() {
        // Байткод инструкций: 106
        // Числовые константы: -9223372036854775808, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatArrayList.getFloat, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.c, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private final void shiftKeys(long arg0) {
        // Байткод инструкций: 98
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatBigArrays.set, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.mask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 60
        // Числовые константы: -1, -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.floats.FloatArrayList.getFloat, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    FloatOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet arg0, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
