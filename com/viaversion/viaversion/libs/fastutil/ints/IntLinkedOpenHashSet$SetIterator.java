package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntLinkedOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class IntLinkedOpenHashSet$SetIterator implements com.viaversion.viaversion.libs.fastutil.ints.IntListIterator {

    // ========== ПОЛЯ ==========
    int prev;
    int next;
    int curr;
    int index;
    final com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    IntLinkedOpenHashSet$SetIterator(com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    IntLinkedOpenHashSet$SetIterator(com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet arg0, int arg1) {
        // Байткод инструкций: 122
        // Строковые константы: "The key ", " does not belong to this set.", "The key " и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 10
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 42
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousInt() {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.key, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.curr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void ensureIndexKnown() {
        // Байткод инструкций: 53
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.index, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.next, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.ensureIndexKnown
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove() {
        // Байткод инструкций: 241
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.ensureIndexKnown, java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.fixPointers и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.curr, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.prev, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.index, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet$SetIterator.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
