package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortLinkedOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ShortLinkedOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.shorts.ShortListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    ShortLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ShortLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet arg0, short arg1) {
        // Байткод инструкций: 122
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short nextShort() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short previousShort() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 241
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
