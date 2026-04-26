package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectAVLTreeSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ObjectAVLTreeSet$SetIterator implements it.unimi.dsi.fastutil.objects.ObjectListIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry prev;
    it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry next;
    it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet this$0;

    // ========== МЕТОДЫ ==========

    ObjectAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ObjectAVLTreeSet$SetIterator(it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.locateKey, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.this$0, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object previous() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.previousEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.updatePrevious, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.updateNext, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.curr, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.prev, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.index, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.next, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
