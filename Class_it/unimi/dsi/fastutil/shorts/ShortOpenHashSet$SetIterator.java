package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ShortOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.shorts.ShortIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.shorts.ShortArrayList wrapped;
    final it.unimi.dsi.fastutil.shorts.ShortOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private ShortOpenHashSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short nextShort() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortArrayList.getShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, it.unimi.dsi.fastutil.shorts.ShortArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.mask, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.shorts.ShortArrayList.getShort, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ShortOpenHashSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortOpenHashSet arg0, it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
