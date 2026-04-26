package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2DoubleLinkedOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Float2DoubleLinkedOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    protected Float2DoubleLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Float2DoubleLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap arg0, float arg1) {
        // Байткод инструкций: 128
        // Строковые константы: "The key ", " does not belong to this map.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.Float.floatToIntBits, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextEntry() {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 245
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.hasPrevious, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(it.unimi.dsi.fastutil.floats.Float2DoubleMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(it.unimi.dsi.fastutil.floats.Float2DoubleMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Float2DoubleLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap arg0, float arg1, it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2DoubleLinkedOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
