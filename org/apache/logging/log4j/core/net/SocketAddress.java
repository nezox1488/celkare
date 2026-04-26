package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/SocketAddress.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SocketAddress {

    // ========== ПОЛЯ ==========
    private final java.net.InetSocketAddress socketAddress;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.net.SocketAddress getLoopback() {
        // Байткод инструкций: 6
        // Вызовы методов: java.net.InetAddress.getLoopbackAddress, org.apache.logging.log4j.core.net.SocketAddress.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SocketAddress(java.net.InetAddress arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.net.InetSocketAddress.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketAddress.socketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetSocketAddress getSocketAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketAddress.socketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPort() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.InetSocketAddress.getPort
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketAddress.socketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.net.InetAddress getAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.InetSocketAddress.getAddress
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketAddress.socketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getHostName() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.InetSocketAddress.getHostName
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketAddress.socketAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.net.SocketAddress$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.net.SocketAddress$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    SocketAddress(java.net.InetAddress arg0, int arg1, org.apache.logging.log4j.core.net.SocketAddress$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.net.SocketAddress.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
