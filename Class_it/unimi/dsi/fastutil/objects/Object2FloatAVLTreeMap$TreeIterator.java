package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2FloatAVLTreeMap$TreeIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2FloatAVLTreeMap$TreeIterator {

    // ========== ПОЛЯ ==========
    it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry prev;
    it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry next;
    it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry curr;
    int index;
    final it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    Object2FloatAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Object2FloatAVLTreeMap$TreeIterator(it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateNext() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.next
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry nextEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.updateNext
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePrevious() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.prev
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry previousEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.updatePrevious
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.updatePrevious, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.updateNext, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.removeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.curr, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.prev, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.index, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.next, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.hasPrevious, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$TreeIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
