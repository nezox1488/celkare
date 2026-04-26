package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/AbstractSocketServer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractSocketServer extends org.apache.logging.log4j.core.LogEventListener implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    protected static final int MAX_PORT = 65534;
    private volatile boolean active;
    protected final org.apache.logging.log4j.core.net.server.LogEventBridge logEventInput;
    protected final org.apache.logging.log4j.Logger logger;

    // ========== МЕТОДЫ ==========

    public AbstractSocketServer(int arg0, org.apache.logging.log4j.core.net.server.LogEventBridge arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "LogEventInput"
        // Вызовы методов: org.apache.logging.log4j.core.LogEventListener.<init>, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.net.server.AbstractSocketServer.active, org.apache.logging.log4j.core.net.server.AbstractSocketServer.logger, org.apache.logging.log4j.core.net.server.AbstractSocketServer.logEventInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isActive() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.server.AbstractSocketServer.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setActive(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.net.server.AbstractSocketServer.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Thread startNewThread() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.<init>, java.lang.Thread.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void shutdown() throws java.lang.Exception;

    public void awaitTermination(java.lang.Thread arg0) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Строковые константы: "quit", "stop", "exit"
        // Вызовы методов: java.io.InputStreamReader.<init>, java.io.BufferedReader.<init>, java.io.BufferedReader.readLine, java.lang.String.equalsIgnoreCase, org.apache.logging.log4j.core.net.server.AbstractSocketServer.shutdown
        // Доступ к полям: java.lang.System.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
