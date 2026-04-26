package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.doubles.DoubleIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.doubles.DoubleArrayList wrapped;
    final it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private DoubleOpenHashSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 76
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 95
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DoubleOpenHashSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet arg0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
