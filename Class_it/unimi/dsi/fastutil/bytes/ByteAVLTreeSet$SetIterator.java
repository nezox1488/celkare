package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteAVLTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteAVLTreeSet$SetIterator implements it.unimi.dsi.fastutil.bytes.ByteListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry prev;
    it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry next;
    it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet this$0;

    // ========== МЕТОДЫ ==========

    ByteAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet arg0, byte arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.locateKey, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.compare, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte nextByte() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte previousByte() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
