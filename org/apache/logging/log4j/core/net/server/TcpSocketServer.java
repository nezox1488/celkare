package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/TcpSocketServer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TcpSocketServer extends org.apache.logging.log4j.core.net.server.AbstractSocketServer {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentMap handlers;
    private final java.net.ServerSocket serverSocket;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.net.server.TcpSocketServer createJsonSocketServer(int arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "createJsonSocketServer"
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.status.StatusLogger.entry, org.apache.logging.log4j.core.net.server.JsonInputStreamLogEventBridge.<init>, org.apache.logging.log4j.core.net.server.TcpSocketServer.<init>, org.apache.logging.log4j.status.StatusLogger.exit
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.server.TcpSocketServer createSerializedSocketServer(int arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.status.StatusLogger.entry, org.apache.logging.log4j.core.net.server.ObjectInputStreamLogEventBridge.<init>, org.apache.logging.log4j.core.net.server.TcpSocketServer.<init>, org.apache.logging.log4j.status.StatusLogger.exit
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.server.TcpSocketServer createSerializedSocketServer(int arg0, int arg1, java.net.InetAddress arg2) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.status.StatusLogger.entry, org.apache.logging.log4j.core.net.server.ObjectInputStreamLogEventBridge.<init>, org.apache.logging.log4j.core.net.server.TcpSocketServer.<init>, org.apache.logging.log4j.status.StatusLogger.exit
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.server.TcpSocketServer createXmlSocketServer(int arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.status.StatusLogger.entry, org.apache.logging.log4j.core.net.server.XmlInputStreamLogEventBridge.<init>, org.apache.logging.log4j.core.net.server.TcpSocketServer.<init>, org.apache.logging.log4j.status.StatusLogger.exit
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void main(java.lang.String[] arg0) throws java.lang.Exception {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.core.net.server.TcpSocketServer$CommandLineArguments.<init>, org.apache.logging.log4j.core.util.BasicCommandLineArguments.parseCommandLine, org.apache.logging.log4j.core.net.server.TcpSocketServer$CommandLineArguments.isHelp, org.apache.logging.log4j.core.net.server.TcpSocketServer$CommandLineArguments.getConfigLocation, org.apache.logging.log4j.core.net.server.AbstractSocketServer$ServerConfigurationFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TcpSocketServer(int arg0, int arg1, java.net.InetAddress arg2, org.apache.logging.log4j.core.net.server.LogEventBridge arg3) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.net.ServerSocket.<init>, org.apache.logging.log4j.core.net.server.TcpSocketServer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TcpSocketServer(int arg0, org.apache.logging.log4j.core.net.server.LogEventBridge arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.net.server.TcpSocketServer.extracted, org.apache.logging.log4j.core.net.server.TcpSocketServer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.net.ServerSocket extracted(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.net.ServerSocket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public TcpSocketServer(int arg0, org.apache.logging.log4j.core.net.server.LogEventBridge arg1, java.net.ServerSocket arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.net.server.AbstractSocketServer.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer.handlers, org.apache.logging.log4j.core.net.server.TcpSocketServer.serverSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 110
        // Строковые константы: "Listening for a connection {}....", "Acepted connection on {}...", "Socket accepted: {}" и еще 1
        // Вызовы методов: org.apache.logging.log4j.Logger.traceEntry, org.apache.logging.log4j.core.net.server.TcpSocketServer.isActive, java.net.ServerSocket.isClosed, org.apache.logging.log4j.Logger.debug, java.net.ServerSocket.accept и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer.logger, org.apache.logging.log4j.core.net.server.TcpSocketServer.serverSocket, org.apache.logging.log4j.core.net.server.TcpSocketServer.handlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.Logger.traceEntry, org.apache.logging.log4j.core.net.server.TcpSocketServer.setActive, java.lang.Thread.currentThread, java.lang.Thread.interrupt, java.net.ServerSocket.close
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer.logger, org.apache.logging.log4j.core.net.server.TcpSocketServer.serverSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.concurrent.ConcurrentMap access$000(org.apache.logging.log4j.core.net.server.TcpSocketServer arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.server.TcpSocketServer.handlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
