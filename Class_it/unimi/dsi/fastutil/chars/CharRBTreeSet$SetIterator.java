package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharRBTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharRBTreeSet$SetIterator implements it.unimi.dsi.fastutil.chars.CharListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry prev;
    it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry next;
    it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.chars.CharRBTreeSet this$0;

    // ========== МЕТОДЫ ==========

    CharRBTreeSet$SetIterator(it.unimi.dsi.fastutil.chars.CharRBTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.chars.CharRBTreeSet.firstEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CharRBTreeSet$SetIterator(it.unimi.dsi.fastutil.chars.CharRBTreeSet arg0, char arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.locateKey, it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.next, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char nextChar() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.chars.CharRBTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
