package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class BooleanOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.booleans.BooleanIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.booleans.BooleanArrayList wrapped;
    final it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private BooleanOpenHashSet$SetIterator(it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean nextBoolean() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.booleans.BooleanArrayList.getBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 95
        // Числовые константы: 262886248, -878682501
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrayList.<init>, it.unimi.dsi.fastutil.booleans.BooleanArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.mask, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.booleans.BooleanArrayList.getBoolean, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.n, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.containsNull, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    BooleanOpenHashSet$SetIterator(it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet arg0, it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
