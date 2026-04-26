package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleRBTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleRBTreeSet$SetIterator implements it.unimi.dsi.fastutil.doubles.DoubleListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry prev;
    it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry next;
    it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet this$0;

    // ========== МЕТОДЫ ==========

    DoubleRBTreeSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.firstEntry, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DoubleRBTreeSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet arg0, double arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.locateKey, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.compare, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.next, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double nextDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double previousDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
