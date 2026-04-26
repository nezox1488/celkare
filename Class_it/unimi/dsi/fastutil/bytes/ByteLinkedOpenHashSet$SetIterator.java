package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteLinkedOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteLinkedOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.bytes.ByteListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    ByteLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteLinkedOpenHashSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet arg0, byte arg1) {
        // Байткод инструкций: 122
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet.link, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte previousByte() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet.link, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.next, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 241
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.curr, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.prev, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.index, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
