package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharBigArrayBigList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharBigArrayBigList$1 implements it.unimi.dsi.fastutil.chars.CharBigListIterator {

    // ========== ПОЛЯ ==========
    long pos;
    long last;
    final long val$index;
    final it.unimi.dsi.fastutil.chars.CharBigArrayBigList this$0;

    // ========== МЕТОДЫ ==========

    CharBigArrayBigList$1(it.unimi.dsi.fastutil.chars.CharBigArrayBigList arg0, long arg1) {
        // Байткод инструкций: 16
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.val$index, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.a, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public long nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void add(char arg0) {
        // Байткод инструкций: 15
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrayBigList.add
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(char arg0) {
        // Байткод инструкций: 18
        // Числовые константы: -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.set
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.last, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 33
        // Числовые константы: -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharBigArrayBigList.removeChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.last, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.chars.CharBigArrayBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
