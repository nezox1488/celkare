package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongLinkedOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LongLinkedOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.longs.LongListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    LongLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LongLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet arg0, long arg1) {
        // Байткод инструкций: 129
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet.link, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousLong() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet.link, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 244
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
