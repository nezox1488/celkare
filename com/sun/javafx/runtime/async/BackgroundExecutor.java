package com.sun.javafx.runtime.async;

// Декомпилировано с демаппингом из: com/sun/javafx/runtime/async/BackgroundExecutor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BackgroundExecutor {

    // ========== ПОЛЯ ==========
    private static java.util.concurrent.ExecutorService instance;
    private static java.util.concurrent.ScheduledExecutorService timerInstance;

    // ========== МЕТОДЫ ==========

    private BackgroundExecutor() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized java.util.concurrent.ExecutorService getExecutor() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.Executors.newCachedThreadPool, java.util.concurrent.ThreadPoolExecutor.setKeepAliveTime
        // Доступ к полям: com.sun.javafx.runtime.async.BackgroundExecutor.instance, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized java.util.concurrent.ScheduledExecutorService getTimer() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.ScheduledThreadPoolExecutor.<init>
        // Доступ к полям: com.sun.javafx.runtime.async.BackgroundExecutor.timerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized void shutdown() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.ExecutorService.shutdown, java.util.concurrent.ScheduledExecutorService.shutdown
        // Доступ к полям: com.sun.javafx.runtime.async.BackgroundExecutor.instance, com.sun.javafx.runtime.async.BackgroundExecutor.timerInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Thread lambda$getTimer$1(java.lang.Runnable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Thread.<init>, java.lang.Thread.setDaemon
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Thread lambda$getExecutor$0(java.lang.Runnable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Thread.<init>, java.lang.Thread.setPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
