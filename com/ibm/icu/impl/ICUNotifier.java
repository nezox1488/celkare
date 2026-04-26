package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUNotifier.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class ICUNotifier {

    // ========== ПОЛЯ ==========
    private final java.lang.Object notifyLock;
    private com.ibm.icu.impl.ICUNotifier$NotifyThread notifyThread;
    private java.util.List listeners;

    // ========== МЕТОДЫ ==========

    public ICUNotifier() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUNotifier.notifyLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(java.util.EventListener arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "Listener invalid for this noti..."
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.ICUNotifier.acceptsListener, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUNotifier.notifyLock, com.ibm.icu.impl.ICUNotifier.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(java.util.EventListener arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Iterator.remove и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUNotifier.notifyLock, com.ibm.icu.impl.ICUNotifier.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyChanged() {
        // Байткод инструкций: 51
        // Вызовы методов: com.ibm.icu.impl.ICUNotifier$NotifyThread.<init>, com.ibm.icu.impl.ICUNotifier$NotifyThread.setDaemon, com.ibm.icu.impl.ICUNotifier$NotifyThread.start, java.util.List.size, java.util.List.toArray и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUNotifier.notifyLock, com.ibm.icu.impl.ICUNotifier.listeners, com.ibm.icu.impl.ICUNotifier.notifyThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean acceptsListener(java.util.EventListener arg0);

    protected abstract void notifyListener(java.util.EventListener arg0);

}
