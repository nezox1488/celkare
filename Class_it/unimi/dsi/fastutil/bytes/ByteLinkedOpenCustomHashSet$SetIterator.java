package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteLinkedOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteLinkedOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.bytes.ByteListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    ByteLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteLinkedOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet arg0, byte arg1) {
        // Байткод инструкций: 135
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte previousByte() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 245
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
