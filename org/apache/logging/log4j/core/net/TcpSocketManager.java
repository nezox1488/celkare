package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/TcpSocketManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TcpSocketManager extends org.apache.logging.log4j.core.net.AbstractSocketManager {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_RECONNECTION_DELAY_MILLIS = 30000;
    private static final int DEFAULT_PORT = 4560;
    private static final org.apache.logging.log4j.core.net.TcpSocketManager$TcpSocketManagerFactory FACTORY;
    private final int reconnectionDelay;
    private org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector reconnector;
    private java.net.Socket socket;
    private final org.apache.logging.log4j.core.net.SocketOptions socketOptions;
    private final boolean retry;
    private final boolean immediateFail;
    private final int connectTimeoutMillis;

    // ========== МЕТОДЫ ==========

    public TcpSocketManager(java.lang.String arg0, java.io.OutputStream arg1, java.net.Socket arg2, java.net.InetAddress arg3, java.lang.String arg4, int arg5, int arg6, int arg7, boolean arg8, org.apache.logging.log4j.core.Layout arg9, int arg10) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TcpSocketManager(java.lang.String arg0, java.io.OutputStream arg1, java.net.Socket arg2, java.net.InetAddress arg3, java.lang.String arg4, int arg5, int arg6, int arg7, boolean arg8, org.apache.logging.log4j.core.Layout arg9, int arg10, org.apache.logging.log4j.core.net.SocketOptions arg11) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.core.net.AbstractSocketManager.<init>, org.apache.logging.log4j.core.net.TcpSocketManager.createReconnector, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.start
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.connectTimeoutMillis, org.apache.logging.log4j.core.net.TcpSocketManager.reconnectionDelay, org.apache.logging.log4j.core.net.TcpSocketManager.socket, org.apache.logging.log4j.core.net.TcpSocketManager.immediateFail, org.apache.logging.log4j.core.net.TcpSocketManager.retry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.net.TcpSocketManager getSocketManager(java.lang.String arg0, int arg1, int arg2, int arg3, boolean arg4, org.apache.logging.log4j.core.Layout arg5, int arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager.getSocketManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.TcpSocketManager getSocketManager(java.lang.String arg0, int arg1, int arg2, int arg3, boolean arg4, org.apache.logging.log4j.core.Layout arg5, int arg6, org.apache.logging.log4j.core.net.SocketOptions arg7) {
        // Байткод инструкций: 46
        // Строковые константы: "A host name is required", "TCP:"
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void write(byte[] arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 99
        // Строковые константы: "Error writing to ", " socket not available", "Error writing to "
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.latch, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.net.TcpSocketManager.getName, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.socket, org.apache.logging.log4j.core.net.TcpSocketManager.reconnector, org.apache.logging.log4j.core.net.TcpSocketManager.immediateFail, org.apache.logging.log4j.core.net.TcpSocketManager.retry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized boolean closeOutputStream() {
        // Байткод инструкций: 41
        // Строковые константы: "Could not close socket {}"
        // Вызовы методов: org.apache.logging.log4j.core.net.AbstractSocketManager.closeOutputStream, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.shutdown, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.interrupt, java.net.Socket.close, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.reconnector, org.apache.logging.log4j.core.net.TcpSocketManager.socket, org.apache.logging.log4j.core.net.TcpSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getConnectTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.connectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 18
        // Строковые константы: "protocol", "tcp", "direction" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.net.AbstractSocketManager.getContentFormat, java.util.HashMap.<init>, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector createReconnector() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.<init>, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.setDaemon, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.setPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.Socket createSocket(java.net.InetAddress arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.net.InetAddress.getHostName, org.apache.logging.log4j.core.net.TcpSocketManager.createSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.Socket createSocket(java.lang.String arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.net.Socket.<init>, java.net.InetSocketAddress.<init>, java.net.Socket.connect, org.apache.logging.log4j.core.net.SocketOptions.apply
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.connectTimeoutMillis, org.apache.logging.log4j.core.net.TcpSocketManager.socketOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.SocketOptions getSocketOptions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.socketOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket getSocket() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(org.apache.logging.log4j.core.net.TcpSocketManager arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.reconnectionDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.io.OutputStream access$100(org.apache.logging.log4j.core.net.TcpSocketManager arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager.getOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$200(org.apache.logging.log4j.core.net.TcpSocketManager arg0, java.io.OutputStream arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager.setOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.net.Socket access$302(org.apache.logging.log4j.core.net.TcpSocketManager arg0, java.net.Socket arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector access$402(org.apache.logging.log4j.core.net.TcpSocketManager arg0, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.reconnector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$600() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$700() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$800() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$1000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$1800() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
