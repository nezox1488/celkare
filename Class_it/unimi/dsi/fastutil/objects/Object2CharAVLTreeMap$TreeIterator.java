package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2CharAVLTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2CharAVLTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry prev;
    it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry next;
    it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Object2CharAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Object2CharAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap.removeChar
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.objects.Object2CharAVLTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
