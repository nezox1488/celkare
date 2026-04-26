package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/JmsServer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class JmsServer extends org.apache.logging.log4j.core.LogEventListener implements javax.jms.MessageListener, org.apache.logging.log4j.core.LifeCycle2 {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicReference state;
    private final org.apache.logging.log4j.core.appender.mom.JmsManager jmsManager;
    private javax.jms.MessageConsumer messageConsumer;

    // ========== МЕТОДЫ ==========

    public JmsServer(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.core.LogEventListener.<init>, java.util.concurrent.atomic.AtomicReference.<init>, java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.net.server.JmsServer.state, org.apache.logging.log4j.core.net.server.JmsServer.jmsManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LifeCycle$State getState() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get
        // Доступ к полям: org.apache.logging.log4j.core.net.server.JmsServer.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onMessage(javax.jms.Message arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "Expected ObjectMessage to cont...", "Received message of type {} an..."
        // Вызовы методов: javax.jms.ObjectMessage.getObject, org.apache.logging.log4j.core.net.server.JmsServer.log, java.lang.Object.getClass, org.apache.logging.log4j.status.StatusLogger.warn, javax.jms.Message.getJMSType
        // Доступ к полям: org.apache.logging.log4j.core.net.server.JmsServer.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialize() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.compareAndSet, org.apache.logging.log4j.core.appender.mom.JmsManager.createMessageConsumer, javax.jms.MessageConsumer.setMessageListener, org.apache.logging.log4j.LoggingException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.server.JmsServer.state, org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.LifeCycle$State.STARTING, org.apache.logging.log4j.core.net.server.JmsServer.jmsManager, org.apache.logging.log4j.core.net.server.JmsServer.messageConsumer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.net.server.JmsServer.stop
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.DEFAULT_STOP_TIMEUNIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "Exception closing {}"
        // Вызовы методов: javax.jms.MessageConsumer.close, org.apache.logging.log4j.status.StatusLogger.debug, org.apache.logging.log4j.core.appender.mom.JmsManager.stop
        // Доступ к полям: org.apache.logging.log4j.core.net.server.JmsServer.messageConsumer, org.apache.logging.log4j.core.net.server.JmsServer.LOGGER, org.apache.logging.log4j.core.net.server.JmsServer.jmsManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStarted() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get
        // Доступ к полям: org.apache.logging.log4j.core.net.server.JmsServer.state, org.apache.logging.log4j.core.LifeCycle$State.STARTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStopped() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get
        // Доступ к полям: org.apache.logging.log4j.core.net.server.JmsServer.state, org.apache.logging.log4j.core.LifeCycle$State.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void run() throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "Type "exit" to quit.", "exit", "Exiting. Kill the application ..."
        // Вызовы методов: org.apache.logging.log4j.core.net.server.JmsServer.start, java.io.PrintStream.println, java.nio.charset.Charset.defaultCharset, java.io.InputStreamReader.<init>, java.io.BufferedReader.<init>
        // Доступ к полям: java.lang.System.out, java.lang.System.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
