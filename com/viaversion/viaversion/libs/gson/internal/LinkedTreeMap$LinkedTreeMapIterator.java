package com.viaversion.viaversion.libs.gson.internal;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/LinkedTreeMap$LinkedTreeMapIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class LinkedTreeMap$LinkedTreeMapIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node next;
    com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node lastReturned;
    int expectedModCount;
    final com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap this$0;

    // ========== МЕТОДЫ ==========

    LinkedTreeMap$LinkedTreeMapIterator(com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.this$0, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.header, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.next, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.next, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.lastReturned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean hasNext() {
        // Байткод инструкций: 12
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.next, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.this$0, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node nextNode() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.NoSuchElementException.<init>, java.util.ConcurrentModificationException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.next, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.this$0, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.header, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.modCount, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void remove() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.removeInternal
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.lastReturned, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.this$0, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.modCount, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$LinkedTreeMapIterator.expectedModCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
