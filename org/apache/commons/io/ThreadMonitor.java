package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/ThreadMonitor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ThreadMonitor implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private final java.lang.Thread thread;
    private final long timeout;

    // ========== МЕТОДЫ ==========

    public static java.lang.Thread start(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Thread.currentThread, org.apache.commons.io.ThreadMonitor.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Thread start(java.lang.Thread arg0, long arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.commons.io.ThreadMonitor.<init>, java.lang.Class.getSimpleName, java.lang.Thread.<init>, java.lang.Thread.setDaemon, java.lang.Thread.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void stop(java.lang.Thread arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Thread.interrupt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ThreadMonitor(java.lang.Thread arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.io.ThreadMonitor.thread, org.apache.commons.io.ThreadMonitor.timeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.io.ThreadMonitor.sleep, java.lang.Thread.interrupt
        // Доступ к полям: org.apache.commons.io.ThreadMonitor.timeout, org.apache.commons.io.ThreadMonitor.thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void sleep(long arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.System.currentTimeMillis, java.lang.Thread.sleep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
