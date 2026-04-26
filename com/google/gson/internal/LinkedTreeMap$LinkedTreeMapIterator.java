package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/LinkedTreeMap$LinkedTreeMapIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class LinkedTreeMap$LinkedTreeMapIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    com.google.gson.internal.LinkedTreeMap$Node next;
    com.google.gson.internal.LinkedTreeMap$Node lastReturned;
    int expectedModCount;
    final com.google.gson.internal.LinkedTreeMap this$0;

    // ========== МЕТОДЫ ==========

    LinkedTreeMap$LinkedTreeMapIterator(com.google.gson.internal.LinkedTreeMap arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.this$0, com.google.gson.internal.LinkedTreeMap.header, com.google.gson.internal.LinkedTreeMap$Node.next, com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.next, com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean hasNext() {
        // Байткод инструкций: 12
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.next, com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.this$0, com.google.gson.internal.LinkedTreeMap.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final com.google.gson.internal.LinkedTreeMap$Node nextNode() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.NoSuchElementException.<init>, java.util.ConcurrentModificationException.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.next, com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.this$0, com.google.gson.internal.LinkedTreeMap.header, com.google.gson.internal.LinkedTreeMap.modCount, com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void remove() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.google.gson.internal.LinkedTreeMap.removeInternal
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.lastReturned, com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.this$0, com.google.gson.internal.LinkedTreeMap.modCount, com.google.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
