package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/UdpSocketServer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class UdpSocketServer extends org.apache.logging.log4j.core.net.server.AbstractSocketServer {

    // ========== ПОЛЯ ==========
    private final java.net.DatagramSocket datagramSocket;
    private final int maxBufferSize = 67584;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.net.server.UdpSocketServer createJsonSocketServer(int arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.net.server.JsonInputStreamLogEventBridge.<init>, org.apache.logging.log4j.core.net.server.UdpSocketServer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.server.UdpSocketServer createSerializedSocketServer(int arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.net.server.ObjectInputStreamLogEventBridge.<init>, org.apache.logging.log4j.core.net.server.UdpSocketServer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.server.UdpSocketServer createXmlSocketServer(int arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.net.server.XmlInputStreamLogEventBridge.<init>, org.apache.logging.log4j.core.net.server.UdpSocketServer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void main(java.lang.String[] arg0) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.logging.log4j.core.net.server.AbstractSocketServer$CommandLineArguments.<init>, org.apache.logging.log4j.core.util.BasicCommandLineArguments.parseCommandLine, org.apache.logging.log4j.core.net.server.AbstractSocketServer$CommandLineArguments.isHelp, org.apache.logging.log4j.core.net.server.AbstractSocketServer$CommandLineArguments.getConfigLocation, org.apache.logging.log4j.core.net.server.AbstractSocketServer$ServerConfigurationFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UdpSocketServer(int arg0, org.apache.logging.log4j.core.net.server.LogEventBridge arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Числовые константы: 67584
        // Вызовы методов: org.apache.logging.log4j.core.net.server.AbstractSocketServer.<init>, java.net.DatagramSocket.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.server.UdpSocketServer.maxBufferSize, org.apache.logging.log4j.core.net.server.UdpSocketServer.datagramSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 100
        // Строковые константы: "OptionalDataException eof=", " length=", "EOF encountered" и еще 1
        // Числовые константы: 67584
        // Вызовы методов: org.apache.logging.log4j.core.net.server.UdpSocketServer.isActive, java.net.DatagramSocket.isClosed, java.net.DatagramPacket.<init>, java.net.DatagramSocket.receive, java.net.DatagramPacket.getData и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.server.UdpSocketServer.datagramSocket, org.apache.logging.log4j.core.net.server.UdpSocketServer.logEventInput, org.apache.logging.log4j.core.net.server.UdpSocketServer.logger, java.io.OptionalDataException.eof, java.io.OptionalDataException.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.net.server.UdpSocketServer.setActive, java.lang.Thread.currentThread, java.lang.Thread.interrupt, java.net.DatagramSocket.close
        // Доступ к полям: org.apache.logging.log4j.core.net.server.UdpSocketServer.datagramSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
