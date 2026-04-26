package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2ObjectRBTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Float2ObjectRBTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry prev;
    it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry next;
    it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Float2ObjectRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Float2ObjectRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap arg0, float arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap.locateKey, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry.next, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.floats.Float2ObjectRBTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
