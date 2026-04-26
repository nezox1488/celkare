package com.turikhay.caf.util;

// Декомпилировано с демаппингом из: com/turikhay/caf/util/Logger$PrintLogger.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Logger$PrintLogger implements com.turikhay.caf.util.Logger {

    // ========== ПОЛЯ ==========
    private final java.io.PrintStream messageStream;
    private final java.io.PrintStream errorStream;
    private static com.turikhay.caf.util.Logger$PrintLogger SYSTEM;

    // ========== МЕТОДЫ ==========

    public Logger$PrintLogger(java.io.PrintStream arg0, java.io.PrintStream arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.turikhay.caf.util.Logger$PrintLogger.messageStream, com.turikhay.caf.util.Logger$PrintLogger.errorStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logMessage(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.turikhay.caf.util.Logger$PrintLogger.messageStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logError(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.turikhay.caf.util.Logger$PrintLogger.errorStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.turikhay.caf.util.Logger$PrintLogger ofSystem() {
        // Байткод инструкций: 11
        // Вызовы методов: com.turikhay.caf.util.Logger$PrintLogger.<init>
        // Доступ к полям: com.turikhay.caf.util.Logger$PrintLogger.SYSTEM, java.lang.System.out, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
