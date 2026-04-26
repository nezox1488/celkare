package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongRBTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LongRBTreeSet$SetIterator implements it.unimi.dsi.fastutil.longs.LongListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry prev;
    it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry next;
    it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.longs.LongRBTreeSet this$0;

    // ========== МЕТОДЫ ==========

    LongRBTreeSet$SetIterator(it.unimi.dsi.fastutil.longs.LongRBTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.longs.LongRBTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LongRBTreeSet$SetIterator(it.unimi.dsi.fastutil.longs.LongRBTreeSet arg0, long arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.locateKey, it.unimi.dsi.fastutil.longs.LongRBTreeSet.compare, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.next, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long nextLong() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousLong() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.longs.LongRBTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
