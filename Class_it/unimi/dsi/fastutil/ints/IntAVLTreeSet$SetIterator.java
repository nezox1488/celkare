package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntAVLTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntAVLTreeSet$SetIterator implements it.unimi.dsi.fastutil.ints.IntListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry prev;
    it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry next;
    it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.ints.IntAVLTreeSet this$0;

    // ========== МЕТОДЫ ==========

    IntAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.ints.IntAVLTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.ints.IntAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    IntAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.ints.IntAVLTreeSet arg0, int arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.ints.IntAVLTreeSet.locateKey, it.unimi.dsi.fastutil.ints.IntAVLTreeSet.compare, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextInt() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousInt() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.ints.IntAVLTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.ints.IntAVLTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.ints.IntAVLTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
