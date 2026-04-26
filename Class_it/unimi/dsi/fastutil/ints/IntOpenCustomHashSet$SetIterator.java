package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.ints.IntIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.ints.IntArrayList wrapped;
    final it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    private IntOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.pos, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.getInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.c, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntArrayList.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.mask, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    IntOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet arg0, it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
