package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectRBTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectRBTreeSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry prev;
    it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry next;
    it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.objects.ObjectRBTreeSet this$0;

    // ========== МЕТОДЫ ==========

    ObjectRBTreeSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectRBTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectRBTreeSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectRBTreeSet arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.locateKey, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.next, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
