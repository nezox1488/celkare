package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleOpenHashBigSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleOpenHashBigSet$SetIterator implements it.unimi.dsi.fastutil.doubles.DoubleIterator {

    // ========== ПОЛЯ ==========
    int base;
    int displ;
    long last;
    long field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.doubles.DoubleArrayList wrapped;
    final it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet this$0;

    // ========== МЕТОДЫ ==========

    private DoubleOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet arg0) {
        // Байткод инструкций: 25
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.base, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 108
        // Числовые константы: -9223372036854775808, 134217728
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.c, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private final void shiftKeys(long arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.set, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 60
        // Числовые константы: -1, -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.last, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DoubleOpenHashBigSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet arg0, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
