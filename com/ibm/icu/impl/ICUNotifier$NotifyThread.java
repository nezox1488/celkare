package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUNotifier$NotifyThread.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ICUNotifier$NotifyThread extends java.lang.Thread {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.impl.ICUNotifier notifier;
    private final java.util.List queue;

    // ========== МЕТОДЫ ==========

    ICUNotifier$NotifyThread(com.ibm.icu.impl.ICUNotifier arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Thread.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUNotifier$NotifyThread.queue, com.ibm.icu.impl.ICUNotifier$NotifyThread.notifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void queue(java.util.EventListener[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.add, java.lang.Object.notify
        // Доступ к полям: com.ibm.icu.impl.ICUNotifier$NotifyThread.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.List.isEmpty, java.lang.Object.wait, java.util.List.remove, com.ibm.icu.impl.ICUNotifier.notifyListener и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUNotifier$NotifyThread.queue, com.ibm.icu.impl.ICUNotifier$NotifyThread.notifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
