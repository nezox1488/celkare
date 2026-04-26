package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/MarlinUtils.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class MarlinUtils {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.logging.PlatformLogger LOG;
    private static final java.lang.ref.Cleaner cleaner;

    // ========== МЕТОДЫ ==========

    private MarlinUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void logInfo(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "INFO: "
        // Вызовы методов: com.sun.javafx.logging.PlatformLogger.info, java.io.PrintStream.print, java.io.PrintStream.println
        // Доступ к полям: com.sun.marlin.MarlinConst.USE_LOGGER, com.sun.marlin.MarlinUtils.LOG, com.sun.marlin.MarlinConst.ENABLE_LOGS, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void logException(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "WARNING: "
        // Вызовы методов: com.sun.javafx.logging.PlatformLogger.warning, java.io.PrintStream.print, java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.marlin.MarlinConst.USE_LOGGER, com.sun.marlin.MarlinUtils.LOG, com.sun.marlin.MarlinConst.ENABLE_LOGS, java.lang.System.out, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.ThreadGroup getRootThreadGroup() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getThreadGroup, java.lang.ThreadGroup.getParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.ref.Cleaner getCleaner() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.marlin.MarlinUtils.cleaner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
