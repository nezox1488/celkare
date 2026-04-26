package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ByteRBTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Char2ByteRBTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry prev;
    it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry next;
    it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Char2ByteRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Char2ByteRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap arg0, char arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap.locateKey, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry.next, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.chars.Char2ByteRBTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
