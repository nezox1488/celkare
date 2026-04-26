package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleLinkedOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleLinkedOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.doubles.DoubleListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    DoubleLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DoubleLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet arg0, double arg1) {
        // Байткод инструкций: 138
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double previousDouble() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 248
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.doubles.DoubleLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
