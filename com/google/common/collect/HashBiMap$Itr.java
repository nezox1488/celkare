package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/HashBiMap$Itr.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class HashBiMap$Itr implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    com.google.common.collect.HashBiMap$BiEntry next;
    com.google.common.collect.HashBiMap$BiEntry toRemove;
    int expectedModCount;
    final com.google.common.collect.HashBiMap this$0;

    // ========== МЕТОДЫ ==========

    HashBiMap$Itr(com.google.common.collect.HashBiMap arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.HashBiMap.access$000, com.google.common.collect.HashBiMap.access$100
        // Доступ к полям: com.google.common.collect.HashBiMap$Itr.this$0, com.google.common.collect.HashBiMap$Itr.next, com.google.common.collect.HashBiMap$Itr.toRemove, com.google.common.collect.HashBiMap$Itr.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.collect.HashBiMap.access$100, java.util.ConcurrentModificationException.<init>
        // Доступ к полям: com.google.common.collect.HashBiMap$Itr.this$0, com.google.common.collect.HashBiMap$Itr.expectedModCount, com.google.common.collect.HashBiMap$Itr.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.HashBiMap$Itr.hasNext, java.util.NoSuchElementException.<init>, com.google.common.collect.HashBiMap$Itr.output
        // Доступ к полям: com.google.common.collect.HashBiMap$Itr.next, com.google.common.collect.HashBiMap$BiEntry.nextInKeyInsertionOrder, com.google.common.collect.HashBiMap$Itr.toRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.collect.HashBiMap.access$100, java.util.ConcurrentModificationException.<init>, com.google.common.collect.CollectPreconditions.checkRemove, com.google.common.collect.HashBiMap.access$200
        // Доступ к полям: com.google.common.collect.HashBiMap$Itr.this$0, com.google.common.collect.HashBiMap$Itr.expectedModCount, com.google.common.collect.HashBiMap$Itr.toRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.Object output(com.google.common.collect.HashBiMap$BiEntry arg0);

}
