package com.sun.javafx.util;

// Декомпилировано с демаппингом из: com/sun/javafx/util/WeakReferenceQueue.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class WeakReferenceQueue {

    // ========== ПОЛЯ ==========
    private final java.lang.ref.ReferenceQueue garbage;
    private java.lang.Object strongRef;
    private com.sun.javafx.util.WeakReferenceQueue$ListEntry head;
    int size;

    // ========== МЕТОДЫ ==========

    public WeakReferenceQueue() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.ReferenceQueue.<init>, com.sun.javafx.util.WeakReferenceQueue$ListEntry.<init>
        // Доступ к полям: com.sun.javafx.util.WeakReferenceQueue.garbage, com.sun.javafx.util.WeakReferenceQueue.strongRef, com.sun.javafx.util.WeakReferenceQueue.head, com.sun.javafx.util.WeakReferenceQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue.cleanup, com.sun.javafx.util.WeakReferenceQueue$ListEntry.<init>, com.sun.javafx.util.WeakReferenceQueue$ListEntry.insert
        // Доступ к полям: com.sun.javafx.util.WeakReferenceQueue.size, com.sun.javafx.util.WeakReferenceQueue.garbage, com.sun.javafx.util.WeakReferenceQueue.head, com.sun.javafx.util.WeakReferenceQueue$ListEntry.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue.cleanup, com.sun.javafx.util.WeakReferenceQueue$ListEntry.get, com.sun.javafx.util.WeakReferenceQueue$ListEntry.remove
        // Доступ к полям: com.sun.javafx.util.WeakReferenceQueue.head, com.sun.javafx.util.WeakReferenceQueue$ListEntry.next, com.sun.javafx.util.WeakReferenceQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cleanup() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, com.sun.javafx.util.WeakReferenceQueue$ListEntry.remove
        // Доступ к полям: com.sun.javafx.util.WeakReferenceQueue.garbage, com.sun.javafx.util.WeakReferenceQueue.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
