package org.apache.logging.log4j.core.appender.mom.jeromq;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/mom/jeromq/JeroMqManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JeroMqManager extends org.apache.logging.log4j.core.appender.AbstractManager {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SYS_PROPERTY_ENABLE_SHUTDOWN_HOOK = "log4j.jeromq.enableShutdownHook";
    public static final java.lang.String SYS_PROPERTY_IO_THREADS = "log4j.jeromq.ioThreads";
    private static final org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager$JeroMqManagerFactory FACTORY;
    private static final org.zeromq.ZMQ$Context CONTEXT;
    private final org.zeromq.ZMQ$Socket publisher;

    // ========== МЕТОДЫ ==========

    private JeroMqManager(java.lang.String arg0, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager$JeroMqConfiguration arg1) {
        // Байткод инструкций: 136
        // Строковые константы: "Created JeroMqManager with {}"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>, org.zeromq.ZMQ$Context.socket, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager$JeroMqConfiguration.access$200, org.zeromq.ZMQ$Socket.setAffinity, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager$JeroMqConfiguration.access$300 и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.CONTEXT, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.publisher, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean send(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.zeromq.ZMQ$Socket.send
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.publisher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.zeromq.ZMQ$Socket.close
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.publisher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager getJeroMqManager(java.lang.String arg0, long arg1, long arg2, boolean arg3, byte[] arg4, boolean arg5, long arg6, long arg7, long arg8, long arg9, int arg10, long arg11, long arg12, long arg13, int arg14, long arg15, int arg16, long arg17, long arg18, long arg19, boolean arg20, java.util.List arg21) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager$JeroMqConfiguration.<init>, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.zeromq.ZMQ$Context getContext() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.zeromq.ZMQ$Context access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    JeroMqManager(java.lang.String arg0, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager$JeroMqConfiguration arg1, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
