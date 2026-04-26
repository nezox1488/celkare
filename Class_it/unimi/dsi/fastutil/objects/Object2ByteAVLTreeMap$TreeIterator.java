package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2ByteAVLTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2ByteAVLTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry prev;
    it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry next;
    it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Object2ByteAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Object2ByteAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap.removeByte
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.objects.Object2ByteAVLTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
