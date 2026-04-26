package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/SslSocketManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SslSocketManager extends org.apache.logging.log4j.core.net.TcpSocketManager {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_PORT = 6514;
    private static final org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory FACTORY;
    private final org.apache.logging.log4j.core.net.ssl.SslConfiguration sslConfig;

    // ========== МЕТОДЫ ==========

    public SslSocketManager(java.lang.String arg0, java.io.OutputStream arg1, java.net.Socket arg2, org.apache.logging.log4j.core.net.ssl.SslConfiguration arg3, java.net.InetAddress arg4, java.lang.String arg5, int arg6, int arg7, int arg8, boolean arg9, org.apache.logging.log4j.core.Layout arg10, int arg11) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.SslSocketManager.sslConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SslSocketManager(java.lang.String arg0, java.io.OutputStream arg1, java.net.Socket arg2, org.apache.logging.log4j.core.net.ssl.SslConfiguration arg3, java.net.InetAddress arg4, java.lang.String arg5, int arg6, int arg7, int arg8, boolean arg9, org.apache.logging.log4j.core.Layout arg10, int arg11, org.apache.logging.log4j.core.net.SocketOptions arg12) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.SslSocketManager.sslConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.net.SslSocketManager getSocketManager(org.apache.logging.log4j.core.net.ssl.SslConfiguration arg0, java.lang.String arg1, int arg2, int arg3, int arg4, boolean arg5, org.apache.logging.log4j.core.Layout arg6, int arg7) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.net.SslSocketManager.getSocketManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.SslSocketManager getSocketManager(org.apache.logging.log4j.core.net.ssl.SslConfiguration arg0, java.lang.String arg1, int arg2, int arg3, int arg4, boolean arg5, org.apache.logging.log4j.core.Layout arg6, int arg7, org.apache.logging.log4j.core.net.SocketOptions arg8) {
        // Байткод инструкций: 47
        // Строковые константы: "A host name is required", "TLS:"
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.net.SslSocketManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.Socket createSocket(java.lang.String arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.net.SslSocketManager.createSslSocketFactory, java.net.InetSocketAddress.<init>, javax.net.ssl.SSLSocketFactory.createSocket, org.apache.logging.log4j.core.net.SslSocketManager.getConnectTimeoutMillis, java.net.Socket.connect
        // Доступ к полям: org.apache.logging.log4j.core.net.SslSocketManager.sslConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javax.net.ssl.SSLSocketFactory createSslSocketFactory(org.apache.logging.log4j.core.net.ssl.SslConfiguration arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.net.ssl.SslConfiguration.getSslSocketFactory, javax.net.ssl.SSLSocketFactory.getDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.SslSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.SslSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$1100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.SslSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javax.net.ssl.SSLSocketFactory access$1300(org.apache.logging.log4j.core.net.ssl.SslConfiguration arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.net.SslSocketManager.createSslSocketFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
