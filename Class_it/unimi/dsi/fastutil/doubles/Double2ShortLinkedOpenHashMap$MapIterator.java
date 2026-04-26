package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ShortLinkedOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2ShortLinkedOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    protected Double2ShortLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Double2ShortLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap arg0, double arg1) {
        // Байткод инструкций: 135
        // Строковые константы: "The key ", " does not belong to this map.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.Double.doubleToLongBits, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextEntry() {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.next, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 248
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.curr, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.prev, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.index, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int back(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.hasPrevious, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.previousEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void set(it.unimi.dsi.fastutil.doubles.Double2ShortMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(it.unimi.dsi.fastutil.doubles.Double2ShortMap$Entry arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Double2ShortLinkedOpenHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap arg0, double arg1, it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortLinkedOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
