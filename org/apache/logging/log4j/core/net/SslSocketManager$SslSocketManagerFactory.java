package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/SslSocketManager$SslSocketManagerFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class SslSocketManager$SslSocketManagerFactory implements org.apache.logging.log4j.core.appender.ManagerFactory {

    // ========== МЕТОДЫ ==========

    private SslSocketManager$SslSocketManagerFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.net.SslSocketManager createManager(java.lang.String arg0, org.apache.logging.log4j.core.net.SslSocketManager$SslFactoryData arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "SslSocketManager ({})"
        // Вызовы методов: org.apache.logging.log4j.core.net.SslSocketManager$SslFactoryData.access$100, org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory.resolveAddress, org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory.createSocket, java.net.Socket.getOutputStream, org.apache.logging.log4j.core.net.SslSocketManager$SslFactoryData.access$200 и другие...
        // Доступ к полям: org.apache.logging.log4j.Level.DEBUG, org.apache.logging.log4j.core.net.SslSocketManager$SslFactoryData.sslConfiguration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.InetAddress resolveAddress(java.lang.String arg0) throws org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory$TlsSocketManagerFactoryException {
        // Байткод инструкций: 21
        // Строковые константы: "Could not find address of {}"
        // Вызовы методов: java.net.InetAddress.getByName, org.apache.logging.log4j.core.net.SslSocketManager.access$1100, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory$TlsSocketManagerFactoryException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkDelay(int arg0, java.io.OutputStream arg1) throws org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory$TlsSocketManagerFactoryException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory$TlsSocketManagerFactoryException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.net.Socket createSocket(org.apache.logging.log4j.core.net.SslSocketManager$SslFactoryData arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.core.net.SslSocketManager.access$1300, javax.net.ssl.SSLSocketFactory.createSocket, org.apache.logging.log4j.core.net.SslSocketManager$SslFactoryData.access$1000, org.apache.logging.log4j.core.net.SocketOptions.apply, org.apache.logging.log4j.core.net.SslSocketManager$SslFactoryData.access$100
        // Доступ к полям: org.apache.logging.log4j.core.net.SslSocketManager$SslFactoryData.sslConfiguration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createManager(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory.createManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    SslSocketManager$SslSocketManagerFactory(org.apache.logging.log4j.core.net.SslSocketManager$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.net.SslSocketManager$SslSocketManagerFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
