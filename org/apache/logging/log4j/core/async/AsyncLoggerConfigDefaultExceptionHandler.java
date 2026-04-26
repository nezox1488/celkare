package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLoggerConfigDefaultExceptionHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AsyncLoggerConfigDefaultExceptionHandler implements com.lmax.disruptor.ExceptionHandler {

    // ========== МЕТОДЫ ==========

    public AsyncLoggerConfigDefaultExceptionHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleEventException(java.lang.Throwable arg0, long arg1, org.apache.logging.log4j.core.async.AsyncLoggerConfigDisruptor$Log4jEventWrapper arg2) {
        // Байткод инструкций: 48
        // Строковые константы: "AsyncLogger error handling eve...", ", value='", "[ERROR calling " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleOnStartException(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "AsyncLogger error starting:"
        // Вызовы методов: java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleOnShutdownException(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "AsyncLogger error shutting dow..."
        // Вызовы методов: java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleEventException(java.lang.Throwable arg0, long arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.async.AsyncLoggerConfigDefaultExceptionHandler.handleEventException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
