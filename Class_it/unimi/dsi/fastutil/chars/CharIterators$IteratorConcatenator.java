package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharIterators$IteratorConcatenator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharIterators$IteratorConcatenator implements it.unimi.dsi.fastutil.chars.CharIterator {

    // ========== ПОЛЯ ==========
    final it.unimi.dsi.fastutil.chars.CharIterator[] instance7;
    int offset;
    int length;
    int lastOffset;

    // ========== МЕТОДЫ ==========

    public CharIterators$IteratorConcatenator(it.unimi.dsi.fastutil.chars.CharIterator[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void advance() {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.advance
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.offset, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.lastOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void remove() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharIterator.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterator.skip, it.unimi.dsi.fastutil.chars.CharIterator.hasNext
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.lastOffset, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.length, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.a, it.unimi.dsi.fastutil.chars.CharIterators$IteratorConcatenator.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
