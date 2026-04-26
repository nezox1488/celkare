package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharIterators$SingletonIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharIterators$SingletonIterator implements it.unimi.dsi.fastutil.chars.CharListIterator {

    // ========== ПОЛЯ ==========
    private final char element;
    private int curr;

    // ========== МЕТОДЫ ==========

    public CharIterators$SingletonIterator(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.curr, it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharIterators$SingletonIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
