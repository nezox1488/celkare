package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/RendererStats$RendererStatsHolder.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class RendererStats$RendererStatsHolder {

    // ========== ПОЛЯ ==========
    private static volatile com.sun.marlin.RendererStats$RendererStatsHolder SINGLETON;
    private final java.util.concurrent.ConcurrentLinkedQueue allStats;

    // ========== МЕТОДЫ ==========

    static synchronized com.sun.marlin.RendererStats$RendererStatsHolder getInstance() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.marlin.RendererStats$RendererStatsHolder.<init>
        // Доступ к полям: com.sun.marlin.RendererStats$RendererStatsHolder.SINGLETON
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void dumpStats() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.RendererStats$RendererStatsHolder.dump
        // Доступ к полям: com.sun.marlin.RendererStats$RendererStatsHolder.SINGLETON
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private RendererStats$RendererStatsHolder() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentLinkedQueue.<init>, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.marlin.RendererStats$RendererStatsHolder.allStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add(java.lang.Object arg0, com.sun.marlin.RendererStats arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.ConcurrentLinkedQueue.add, com.sun.marlin.MarlinUtils.getCleaner, java.lang.ref.Cleaner.register
        // Доступ к полям: com.sun.marlin.RendererStats$RendererStatsHolder.allStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void remove(com.sun.marlin.RendererStats arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.RendererStats.dump, java.util.concurrent.ConcurrentLinkedQueue.remove
        // Доступ к полям: com.sun.marlin.RendererStats$RendererStatsHolder.allStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dump() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.ConcurrentLinkedQueue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.marlin.RendererStats.dump
        // Доступ к полям: com.sun.marlin.RendererStats$RendererStatsHolder.allStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$add$1(com.sun.marlin.RendererStats arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.marlin.RendererStats$RendererStatsHolder.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$new$0() {
        // Байткод инструкций: 18
        // Строковые константы: "MarlinStatsHook"
        // Вызовы методов: com.sun.marlin.MarlinUtils.getRootThreadGroup, com.sun.marlin.RendererStats$RendererStatsHolder$1.<init>, java.lang.Thread.<init>, java.lang.Thread.setContextClassLoader, java.lang.Runtime.getRuntime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
