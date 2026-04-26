package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2LongLinkedOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2LongLinkedOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    protected Double2LongLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Double2LongLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap arg0, double arg1) {
        // Байткод инструкций: 135
        // Строковые константы: "The key ", " does not belong to this map.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.Double.doubleToLongBits, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextEntry() {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 248
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.hasPrevious, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(it.unimi.dsi.fastutil.doubles.Double2LongMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(it.unimi.dsi.fastutil.doubles.Double2LongMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Double2LongLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap arg0, double arg1, it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongLinkedOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
