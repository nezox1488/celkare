package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ReferenceRBTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2ReferenceRBTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry prev;
    it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry next;
    it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Double2ReferenceRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Double2ReferenceRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap arg0, double arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry.next, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.doubles.Double2ReferenceRBTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
