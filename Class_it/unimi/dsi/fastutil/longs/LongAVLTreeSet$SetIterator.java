package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongAVLTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LongAVLTreeSet$SetIterator implements it.unimi.dsi.fastutil.longs.LongListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry prev;
    it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry next;
    it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.longs.LongAVLTreeSet this$0;

    // ========== МЕТОДЫ ==========

    LongAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.longs.LongAVLTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LongAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.longs.LongAVLTreeSet arg0, long arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.locateKey, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.compare, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long nextLong() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousLong() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
