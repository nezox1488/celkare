package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2FloatLinkedOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Object2FloatLinkedOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    protected Object2FloatLinkedOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.next, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Object2FloatLinkedOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 134
        // Строковые константы: "The key ", " does not belong to this map.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.Hash$Strategy.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.next, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.index, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.next, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextEntry() {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.next, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 255
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.curr, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.prev, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.index, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.hasPrevious, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(it.unimi.dsi.fastutil.objects.Object2FloatMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(it.unimi.dsi.fastutil.objects.Object2FloatMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Object2FloatLinkedOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap arg0, java.lang.Object arg1, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
