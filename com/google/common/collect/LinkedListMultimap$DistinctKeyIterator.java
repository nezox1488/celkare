package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/LinkedListMultimap$DistinctKeyIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class LinkedListMultimap$DistinctKeyIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    final java.util.Set seenKeys;
    com.google.common.collect.LinkedListMultimap$Node next;
    com.google.common.collect.LinkedListMultimap$Node current;
    int expectedModCount;
    final com.google.common.collect.LinkedListMultimap this$0;

    // ========== МЕТОДЫ ==========

    private LinkedListMultimap$DistinctKeyIterator(com.google.common.collect.LinkedListMultimap arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.LinkedListMultimap.keySet, java.util.Set.size, com.google.common.collect.Sets.newHashSetWithExpectedSize, com.google.common.collect.LinkedListMultimap.access$200
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.this$0, com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.seenKeys, com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.next, com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkForConcurrentModification() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.LinkedListMultimap.access$000, java.util.ConcurrentModificationException.<init>
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.this$0, com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.checkForConcurrentModification
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.checkForConcurrentModification, com.google.common.collect.LinkedListMultimap.access$300, java.util.Set.add
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.next, com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.current, com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.seenKeys, com.google.common.collect.LinkedListMultimap$Node.key, com.google.common.collect.LinkedListMultimap$Node.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.checkForConcurrentModification, com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.LinkedListMultimap.access$500, com.google.common.collect.LinkedListMultimap.access$000
        // Доступ к полям: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.current, com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.this$0, com.google.common.collect.LinkedListMultimap$Node.key, com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LinkedListMultimap$DistinctKeyIterator(com.google.common.collect.LinkedListMultimap arg0, com.google.common.collect.LinkedListMultimap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.LinkedListMultimap$DistinctKeyIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
