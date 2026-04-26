package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ShortRBTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2ShortRBTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry prev;
    it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry next;
    it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Double2ShortRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Double2ShortRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap arg0, double arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry.next, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.doubles.Double2ShortRBTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
