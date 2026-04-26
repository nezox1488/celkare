package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortRBTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ShortRBTreeSet$SetIterator implements it.unimi.dsi.fastutil.shorts.ShortListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry prev;
    it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry next;
    it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.shorts.ShortRBTreeSet this$0;

    // ========== МЕТОДЫ ==========

    ShortRBTreeSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortRBTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ShortRBTreeSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortRBTreeSet arg0, short arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.locateKey, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.next, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short nextShort() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short previousShort() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
