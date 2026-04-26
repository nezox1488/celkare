package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ObjectAVLTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2ObjectAVLTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry prev;
    it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry next;
    it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Double2ObjectAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Double2ObjectAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap arg0, double arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
