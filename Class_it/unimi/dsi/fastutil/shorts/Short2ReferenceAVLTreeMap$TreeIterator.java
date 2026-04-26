package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2ReferenceAVLTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Short2ReferenceAVLTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry prev;
    it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry next;
    it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Short2ReferenceAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Short2ReferenceAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap arg0, short arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.shorts.Short2ReferenceAVLTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
