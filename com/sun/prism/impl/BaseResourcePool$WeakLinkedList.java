package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/BaseResourcePool$WeakLinkedList.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class BaseResourcePool$WeakLinkedList {

    // ========== ПОЛЯ ==========
    final java.lang.ref.WeakReference theResourceRef;
    final long size;
    com.sun.prism.impl.BaseResourcePool$WeakLinkedList next;

    // ========== МЕТОДЫ ==========

    BaseResourcePool$WeakLinkedList() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.theResourceRef, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    BaseResourcePool$WeakLinkedList(com.sun.prism.impl.ManagedResource arg0, long arg1, com.sun.prism.impl.BaseResourcePool$WeakLinkedList arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.theResourceRef, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.size, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void insert(com.sun.prism.impl.ManagedResource arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.<init>
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.impl.ManagedResource getResource() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.ref.WeakReference.get
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.theResourceRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
