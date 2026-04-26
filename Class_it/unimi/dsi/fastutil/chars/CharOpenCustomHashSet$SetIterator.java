package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.chars.CharIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.chars.CharArrayList wrapped;
    final it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    private CharOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.pos, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.getChar и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.c, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.CharArrayList.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.mask, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.chars.CharArrayList.getChar, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CharOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet arg0, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
