package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortLinkedOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ShortLinkedOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.shorts.ShortListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    ShortLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ShortLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet arg0, short arg1) {
        // Байткод инструкций: 135
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.shorts.ShortHash$Strategy.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short nextShort() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short previousShort() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 245
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.shorts.ShortHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.shorts.ShortLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
