package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortAVLTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ShortAVLTreeSet$SetIterator implements it.unimi.dsi.fastutil.shorts.ShortListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry prev;
    it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry next;
    it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet this$0;

    // ========== МЕТОДЫ ==========

    ShortAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ShortAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet arg0, short arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.locateKey, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short nextShort() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short previousShort() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
