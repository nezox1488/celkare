package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/LinkedHashTreeMap$LinkedTreeMapIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class LinkedHashTreeMap$LinkedTreeMapIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    com.google.gson.internal.LinkedHashTreeMap$Node next;
    com.google.gson.internal.LinkedHashTreeMap$Node lastReturned;
    int expectedModCount;
    final com.google.gson.internal.LinkedHashTreeMap this$0;

    // ========== МЕТОДЫ ==========

    LinkedHashTreeMap$LinkedTreeMapIterator(com.google.gson.internal.LinkedHashTreeMap arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.this$0, com.google.gson.internal.LinkedHashTreeMap.header, com.google.gson.internal.LinkedHashTreeMap$Node.next, com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.next, com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean hasNext() {
        // Байткод инструкций: 12
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.next, com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.this$0, com.google.gson.internal.LinkedHashTreeMap.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final com.google.gson.internal.LinkedHashTreeMap$Node nextNode() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.NoSuchElementException.<init>, java.util.ConcurrentModificationException.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.next, com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.this$0, com.google.gson.internal.LinkedHashTreeMap.header, com.google.gson.internal.LinkedHashTreeMap.modCount, com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void remove() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.google.gson.internal.LinkedHashTreeMap.removeInternal
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.lastReturned, com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.this$0, com.google.gson.internal.LinkedHashTreeMap.modCount, com.google.gson.internal.LinkedHashTreeMap$LinkedTreeMapIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
