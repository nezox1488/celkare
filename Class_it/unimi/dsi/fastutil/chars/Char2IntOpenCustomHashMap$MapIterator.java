package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2IntOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Char2IntOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.chars.CharArrayList wrapped;
    final it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Char2IntOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 98
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.getChar, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.CharArrayList.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.key, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.mask, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.chars.CharArrayList.getChar, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.n, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Char2IntOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap arg0, it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
