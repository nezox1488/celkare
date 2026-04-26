package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/TcpSocketServer$SocketHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TcpSocketServer$SocketHandler extends org.apache.logging.log4j.core.util.Log4jThread {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream inputStream;
    private volatile boolean shutdown;
    final org.apache.logging.log4j.core.net.server.TcpSocketServer this$0;

    // ========== МЕТОДЫ ==========

    public TcpSocketServer$SocketHandler(org.apache.logging.log4j.core.net.server.TcpSocketServer arg0, java.net.Socket arg1) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.<init>, java.net.Socket.getInputStream, org.apache.logging.log4j.core.net.server.LogEventBridge.wrapStream
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer$SocketHandler.this$0, org.apache.logging.log4j.core.net.server.TcpSocketServer$SocketHandler.shutdown, org.apache.logging.log4j.core.net.server.TcpSocketServer.logEventInput, org.apache.logging.log4j.core.net.server.TcpSocketServer$SocketHandler.inputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 94
        // Строковые константы: "OptionalDataException eof=", " length=", "IOException encountered while ..."
        // Вызовы методов: org.apache.logging.log4j.Logger.traceEntry, org.apache.logging.log4j.core.net.server.LogEventBridge.logEvents, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer$SocketHandler.this$0, org.apache.logging.log4j.core.net.server.TcpSocketServer.logger, org.apache.logging.log4j.core.net.server.TcpSocketServer$SocketHandler.shutdown, org.apache.logging.log4j.core.net.server.TcpSocketServer.logEventInput, org.apache.logging.log4j.core.net.server.TcpSocketServer$SocketHandler.inputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.net.server.TcpSocketServer$SocketHandler.interrupt
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer$SocketHandler.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
