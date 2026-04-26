package org.apache.logging.log4j.core.appender.mom.jeromq;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/mom/jeromq/JeroMqAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JeroMqAppender extends org.apache.logging.log4j.core.appender.AbstractAppender {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_BACKLOG = 100;
    private static final int DEFAULT_IVL = 100;
    private static final int DEFAULT_RCV_HWM = 1000;
    private static final int DEFAULT_SND_HWM = 1000;
    private final org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager manager;
    private final java.util.List endpoints;
    private int sendRcFalse;
    private int sendRcTrue;

    // ========== МЕТОДЫ ==========

    private JeroMqAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.Layout arg2, boolean arg3, java.util.List arg4, long arg5, long arg6, boolean arg7, byte[] arg8, boolean arg9, long arg10, long arg11, long arg12, long arg13, int arg14, long arg15, long arg16, long arg17, int arg18, long arg19, int arg20, long arg21, long arg22, long arg23, boolean arg24) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.getJeroMqManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.manager, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.endpoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender createAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.config.Property[] arg3, boolean arg4, long arg5, long arg6, boolean arg7, byte[] arg8, boolean arg9, long arg10, long arg11, long arg12, long arg13, int arg14, long arg15, long arg16, long arg17, int arg18, long arg19, int arg20, long arg21, long arg22, long arg23, boolean arg24) {
        // Байткод инструкций: 92
        // Строковые константы: "endpoint", "Creating JeroMqAppender with n..."
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.createDefaultLayout, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.Property.getName, java.lang.String.equalsIgnoreCase, org.apache.logging.log4j.core.config.Property.getValue и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "Appender {} could not send mes..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.getLayout, org.apache.logging.log4j.core.Layout.toByteArray, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.send, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.getName, java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.manager, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.sendRcTrue, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.sendRcFalse, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractAppender.stop, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqManager.stop, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int getSendRcFalse() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.sendRcFalse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getSendRcTrue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.sendRcTrue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void resetSendRcs() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.sendRcFalse, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.sendRcTrue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "JeroMqAppender{name=", ", state=", ", manager=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.getName, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.getState, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.manager, org.apache.logging.log4j.core.appender.mom.jeromq.JeroMqAppender.endpoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
