package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.ints.IntIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.ints.IntArrayList wrapped;
    final it.unimi.dsi.fastutil.ints.IntOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private IntOpenHashSet$SetIterator(it.unimi.dsi.fastutil.ints.IntOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.ints.IntOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.getInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.ints.IntArrayList.<init>, it.unimi.dsi.fastutil.ints.IntArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenHashSet.key, it.unimi.dsi.fastutil.ints.IntOpenHashSet.mask, it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.ints.IntArrayList.getInt, it.unimi.dsi.fastutil.ints.IntOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntOpenHashSet.n, it.unimi.dsi.fastutil.ints.IntOpenHashSet.containsNull, it.unimi.dsi.fastutil.ints.IntOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    IntOpenHashSet$SetIterator(it.unimi.dsi.fastutil.ints.IntOpenHashSet arg0, it.unimi.dsi.fastutil.ints.IntOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
