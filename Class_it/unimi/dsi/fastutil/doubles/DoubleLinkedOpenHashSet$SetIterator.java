package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleLinkedOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleLinkedOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.doubles.DoubleListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    DoubleLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DoubleLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet arg0, double arg1) {
        // Байткод инструкций: 136
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.Double.doubleToLongBits, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet.link, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double previousDouble() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet.link, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 246
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
