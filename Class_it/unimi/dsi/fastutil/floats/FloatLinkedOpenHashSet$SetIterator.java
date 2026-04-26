package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatLinkedOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FloatLinkedOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.floats.FloatListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    FloatLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    FloatLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet arg0, float arg1) {
        // Байткод инструкций: 129
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.Float.floatToIntBits, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float nextFloat() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet.link, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float previousFloat() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet.link, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 243
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.floats.FloatLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
