package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharLinkedOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharLinkedOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.chars.CharListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    CharLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CharLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet arg0, char arg1) {
        // Байткод инструкций: 135
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char nextChar() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previousChar() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 245
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
