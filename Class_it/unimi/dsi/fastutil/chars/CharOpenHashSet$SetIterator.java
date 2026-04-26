package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.chars.CharIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.chars.CharArrayList wrapped;
    final it.unimi.dsi.fastutil.chars.CharOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private CharOpenHashSet$SetIterator(it.unimi.dsi.fastutil.chars.CharOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharOpenHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.chars.CharOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.getChar и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharOpenHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.CharArrayList.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharOpenHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenHashSet.mask, it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.chars.CharArrayList.getChar, it.unimi.dsi.fastutil.chars.CharOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharOpenHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CharOpenHashSet$SetIterator(it.unimi.dsi.fastutil.chars.CharOpenHashSet arg0, it.unimi.dsi.fastutil.chars.CharOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
