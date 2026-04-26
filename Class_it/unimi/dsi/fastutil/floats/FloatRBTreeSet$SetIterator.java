package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatRBTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FloatRBTreeSet$SetIterator implements it.unimi.dsi.fastutil.floats.FloatListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry prev;
    it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry next;
    it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.floats.FloatRBTreeSet this$0;

    // ========== МЕТОДЫ ==========

    FloatRBTreeSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatRBTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    FloatRBTreeSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatRBTreeSet arg0, float arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.locateKey, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.next, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float nextFloat() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float previousFloat() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
