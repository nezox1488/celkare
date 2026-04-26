package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharArrayList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharArrayList$1 implements it.unimi.dsi.fastutil.chars.CharListIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    final int val$index;
    final it.unimi.dsi.fastutil.chars.CharArrayList this$0;

    // ========== МЕТОДЫ ==========

    CharArrayList$1(it.unimi.dsi.fastutil.chars.CharArrayList arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.this$0, it.unimi.dsi.fastutil.chars.CharArrayList$1.val$index, it.unimi.dsi.fastutil.chars.CharArrayList$1.pos, it.unimi.dsi.fastutil.chars.CharArrayList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.pos, it.unimi.dsi.fastutil.chars.CharArrayList$1.this$0, it.unimi.dsi.fastutil.chars.CharArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayList$1.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.this$0, it.unimi.dsi.fastutil.chars.CharArrayList.a, it.unimi.dsi.fastutil.chars.CharArrayList$1.pos, it.unimi.dsi.fastutil.chars.CharArrayList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayList$1.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.this$0, it.unimi.dsi.fastutil.chars.CharArrayList.a, it.unimi.dsi.fastutil.chars.CharArrayList$1.pos, it.unimi.dsi.fastutil.chars.CharArrayList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(char arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrayList.add
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.this$0, it.unimi.dsi.fastutil.chars.CharArrayList$1.pos, it.unimi.dsi.fastutil.chars.CharArrayList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(char arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.set
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.last, it.unimi.dsi.fastutil.chars.CharArrayList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharArrayList.removeChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrayList$1.last, it.unimi.dsi.fastutil.chars.CharArrayList$1.this$0, it.unimi.dsi.fastutil.chars.CharArrayList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
