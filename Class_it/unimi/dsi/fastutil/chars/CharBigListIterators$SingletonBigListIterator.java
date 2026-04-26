package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharBigListIterators$SingletonBigListIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharBigListIterators$SingletonBigListIterator implements it.unimi.dsi.fastutil.chars.CharBigListIterator {

    // ========== ПОЛЯ ==========
    private final char element;
    private int curr;

    // ========== МЕТОДЫ ==========

    public CharBigListIterators$SingletonBigListIterator(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.curr, it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.curr, it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public long nextIndex() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousIndex() {
        // Байткод инструкций: 6
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigListIterators$SingletonBigListIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
