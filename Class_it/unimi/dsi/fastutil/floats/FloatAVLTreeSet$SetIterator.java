package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatAVLTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FloatAVLTreeSet$SetIterator implements it.unimi.dsi.fastutil.floats.FloatListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry prev;
    it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry next;
    it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.floats.FloatAVLTreeSet this$0;

    // ========== МЕТОДЫ ==========

    FloatAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatAVLTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    FloatAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatAVLTreeSet arg0, float arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.locateKey, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float nextFloat() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float previousFloat() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
