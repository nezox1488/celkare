package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/AbstractSocketManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractSocketManager extends org.apache.logging.log4j.core.appender.OutputStreamManager {

    // ========== ПОЛЯ ==========
    protected final java.net.InetAddress inetAddress;
    protected final java.lang.String host;
    protected final int port;

    // ========== МЕТОДЫ ==========

    public AbstractSocketManager(java.lang.String arg0, java.io.OutputStream arg1, java.net.InetAddress arg2, java.lang.String arg3, int arg4, org.apache.logging.log4j.core.Layout arg5, boolean arg6, int arg7) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.AbstractSocketManager.inetAddress, org.apache.logging.log4j.core.net.AbstractSocketManager.host, org.apache.logging.log4j.core.net.AbstractSocketManager.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 22
        // Строковые константы: "port", "address"
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.getContentFormat, java.util.HashMap.<init>, java.lang.Integer.toString, java.util.Map.put, java.net.InetAddress.getHostAddress
        // Доступ к полям: org.apache.logging.log4j.core.net.AbstractSocketManager.port, org.apache.logging.log4j.core.net.AbstractSocketManager.inetAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
