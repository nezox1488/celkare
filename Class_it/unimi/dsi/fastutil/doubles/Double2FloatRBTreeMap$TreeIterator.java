package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2FloatRBTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2FloatRBTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry prev;
    it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry next;
    it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Double2FloatRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Double2FloatRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap arg0, double arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry.next, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.doubles.Double2FloatRBTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
