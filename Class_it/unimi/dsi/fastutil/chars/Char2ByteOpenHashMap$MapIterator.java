package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ByteOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Char2ByteOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.chars.CharArrayList wrapped;
    final it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Char2ByteOpenHashMap$MapIterator(it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 90
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.getChar, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.CharArrayList.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.chars.CharArrayList.getChar, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Char2ByteOpenHashMap$MapIterator(it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap arg0, it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
