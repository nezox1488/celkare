package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/DisruptorUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class DisruptorUtil {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final int RINGBUFFER_MIN_SIZE = 128;
    private static final int RINGBUFFER_DEFAULT_SIZE = 262144;
    private static final int RINGBUFFER_NO_GC_DEFAULT_SIZE = 4096;

    // ========== МЕТОДЫ ==========

    private DisruptorUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long getTimeout(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getLongProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static com.lmax.disruptor.WaitStrategy createWaitStrategy(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "AsyncLogger.", "AsyncLogger.Timeout", "AsyncLoggerConfig.Timeout"
        // Числовые константы: 10
        // Вызовы методов: java.lang.String.startsWith, org.apache.logging.log4j.core.async.DisruptorUtil.getTimeout, org.apache.logging.log4j.core.async.DisruptorUtil.createWaitStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.lmax.disruptor.WaitStrategy createWaitStrategy(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 97
        // Строковые константы: "TIMEOUT", "property {}={}", "SLEEP" и еще 4
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.Logger.trace, java.lang.String.toUpperCase, java.lang.String.hashCode и другие...
        // Доступ к полям: org.apache.logging.log4j.core.async.DisruptorUtil.LOGGER, java.util.Locale.ROOT, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int calculateRingBufferSize(java.lang.String arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "Invalid RingBufferSize {}, usi...", "Invalid RingBufferSize {}, usi..."
        // Числовые константы: 262144
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, java.lang.String.valueOf, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.Integer.parseInt, java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.ENABLE_THREADLOCALS, org.apache.logging.log4j.core.async.DisruptorUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.lmax.disruptor.ExceptionHandler getAsyncLoggerExceptionHandler() {
        // Байткод инструкций: 30
        // Строковые константы: "AsyncLogger.ExceptionHandler", "Invalid AsyncLogger.ExceptionH..."
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.core.async.AsyncLoggerDefaultExceptionHandler.<init>, org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.newInstance
        // Доступ к полям: org.apache.logging.log4j.core.async.DisruptorUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.lmax.disruptor.ExceptionHandler getAsyncLoggerConfigExceptionHandler() {
        // Байткод инструкций: 30
        // Строковые константы: "AsyncLoggerConfig.ExceptionHan...", "Invalid AsyncLoggerConfig.Exce..."
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.core.async.AsyncLoggerConfigDefaultExceptionHandler.<init>, org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.newInstance
        // Доступ к полям: org.apache.logging.log4j.core.async.DisruptorUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long getExecutorThreadId(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Could not obtain executor thre...", "Could not obtain executor thre..."
        // Вызовы методов: org.apache.logging.log4j.core.async.DisruptorUtil$1.<init>, java.util.concurrent.ExecutorService.submit, java.util.concurrent.Future.get, java.lang.Long.longValue, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
