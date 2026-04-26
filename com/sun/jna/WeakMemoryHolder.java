package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/WeakMemoryHolder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WeakMemoryHolder {

    // ========== ПОЛЯ ==========
    java.lang.ref.ReferenceQueue referenceQueue;
    java.util.IdentityHashMap backingMap;

    // ========== МЕТОДЫ ==========

    public WeakMemoryHolder() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.ReferenceQueue.<init>, java.util.IdentityHashMap.<init>
        // Доступ к полям: com.sun.jna.WeakMemoryHolder.referenceQueue, com.sun.jna.WeakMemoryHolder.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void put(java.lang.Object arg0, com.sun.jna.Memory arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.WeakMemoryHolder.clean, java.lang.ref.WeakReference.<init>, java.util.IdentityHashMap.put
        // Доступ к полям: com.sun.jna.WeakMemoryHolder.referenceQueue, com.sun.jna.WeakMemoryHolder.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void clean() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, java.util.IdentityHashMap.remove
        // Доступ к полям: com.sun.jna.WeakMemoryHolder.referenceQueue, com.sun.jna.WeakMemoryHolder.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
