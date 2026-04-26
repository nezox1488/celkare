package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharIterators$ArrayIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharIterators$ArrayIterator implements it.unimi.dsi.fastutil.chars.CharListIterator {

    // ========== ПОЛЯ ==========
    private final char[] array;
    private final int offset;
    private final int length;
    private int curr;

    // ========== МЕТОДЫ ==========

    public CharIterators$ArrayIterator(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.array, it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.offset, it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.array, it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.offset, it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.array, it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.offset, it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int skip(int arg0) {
        // Байткод инструкций: 28
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.length, it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$ArrayIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
