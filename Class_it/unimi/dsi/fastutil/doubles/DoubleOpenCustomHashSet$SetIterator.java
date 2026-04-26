package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.doubles.DoubleIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.doubles.DoubleArrayList wrapped;
    final it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    private DoubleOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.pos, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 76
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.c, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 97
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DoubleOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet arg0, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
