package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/LoggerContext$1.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class LoggerContext$1 implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final long val$shutdownTimeoutMillis;
    final org.apache.logging.log4j.core.LoggerContext this$0;

    // ========== МЕТОДЫ ==========

    LoggerContext$1(org.apache.logging.log4j.core.LoggerContext arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext$1.this$0, org.apache.logging.log4j.core.LoggerContext$1.val$shutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 17
        // Строковые константы: "Stopping LoggerContext[name={}..."
        // Вызовы методов: org.apache.logging.log4j.core.LoggerContext.getName, org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.LoggerContext.stop
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext$1.this$0, org.apache.logging.log4j.core.AbstractLifeCycle.LOGGER, org.apache.logging.log4j.core.util.ShutdownCallbackRegistry.SHUTDOWN_HOOK_MARKER, org.apache.logging.log4j.core.LoggerContext$1.val$shutdownTimeoutMillis, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "Shutdown callback for LoggerCo..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.LoggerContext.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.LoggerContext$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
