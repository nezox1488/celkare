package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteRBTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteRBTreeSet$SetIterator implements it.unimi.dsi.fastutil.bytes.ByteListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry prev;
    it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry next;
    it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.bytes.ByteRBTreeSet this$0;

    // ========== МЕТОДЫ ==========

    ByteRBTreeSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteRBTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet.firstEntry, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteRBTreeSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteRBTreeSet arg0, byte arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet.locateKey, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet.compare, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry.next, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry.key, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte nextByte() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte previousByte() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteRBTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
