package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleAVLTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleAVLTreeSet$SetIterator implements it.unimi.dsi.fastutil.doubles.DoubleListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry prev;
    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry next;
    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet this$0;

    // ========== МЕТОДЫ ==========

    DoubleAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DoubleAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet arg0, double arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet.locateKey, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet.compare, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double nextDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double previousDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleAVLTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
