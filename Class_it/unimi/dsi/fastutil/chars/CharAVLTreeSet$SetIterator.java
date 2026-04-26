package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharAVLTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharAVLTreeSet$SetIterator implements it.unimi.dsi.fastutil.chars.CharListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry prev;
    it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry next;
    it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.chars.CharAVLTreeSet this$0;

    // ========== МЕТОДЫ ==========

    CharAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.chars.CharAVLTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.chars.CharAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CharAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.chars.CharAVLTreeSet arg0, char arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.chars.CharAVLTreeSet.locateKey, it.unimi.dsi.fastutil.chars.CharAVLTreeSet.compare, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char nextChar() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.chars.CharAVLTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.chars.CharAVLTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharAVLTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
