package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharIterators$IntervalIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharIterators$IntervalIterator implements it.unimi.dsi.fastutil.chars.CharListIterator {

    // ========== ПОЛЯ ==========
    private final char from;
    private final char field8;
    char curr;

    // ========== МЕТОДЫ ==========

    public CharIterators$IntervalIterator(char arg0, char arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.from, it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int nextIndex() {
        // Байткод инструкций: 6
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int skip(int arg0) {
        // Байткод инструкций: 29
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 29
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$IntervalIterator.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
