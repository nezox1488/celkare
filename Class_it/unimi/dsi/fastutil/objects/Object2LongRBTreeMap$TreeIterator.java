package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2LongRBTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2LongRBTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry prev;
    it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry next;
    it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Object2LongRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Object2LongRBTreeMap$TreeIterator(it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.removeLong
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
