package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ShortOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.shorts.ShortIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.shorts.ShortArrayList wrapped;
    final it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    private ShortOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.pos, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short nextShort() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortArrayList.getShort и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.c, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.ShortArrayList.<init>, it.unimi.dsi.fastutil.shorts.ShortArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.key, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.mask, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.shorts.ShortArrayList.getShort, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.n, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ShortOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet arg0, it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
