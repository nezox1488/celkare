package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2DoubleRBTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2DoubleRBTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry prev;
    it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry next;
    it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Double2DoubleRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Double2DoubleRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap arg0, double arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry.next, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.doubles.Double2DoubleRBTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
