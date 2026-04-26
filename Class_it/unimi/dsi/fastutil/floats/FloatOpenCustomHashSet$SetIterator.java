package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FloatOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.floats.FloatIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.floats.FloatArrayList wrapped;
    final it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    private FloatOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.pos, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float nextFloat() {
        // Байткод инструкций: 74
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatArrayList.getFloat, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.c, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 95
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.FloatArrayList.<init>, it.unimi.dsi.fastutil.floats.FloatArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.mask, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.floats.FloatArrayList.getFloat, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    FloatOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet arg0, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
