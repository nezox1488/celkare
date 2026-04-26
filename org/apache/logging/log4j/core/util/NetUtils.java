package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/NetUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class NetUtils {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String UNKNOWN_LOCALHOST = "UNKNOWN_LOCALHOST";

    // ========== МЕТОДЫ ==========

    private NetUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getLocalHostname() {
        // Байткод инструкций: 63
        // Строковые константы: "Could not determine local host...", "UNKNOWN_LOCALHOST", "Could not determine local host..." и еще 1
        // Вызовы методов: java.net.InetAddress.getLocalHost, java.net.InetAddress.getHostName, java.net.NetworkInterface.getNetworkInterfaces, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.NetUtils.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URI toURI(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.net.URI.<init>, java.net.URL.<init>, java.net.URL.getProtocol, java.net.URL.getHost, java.net.URL.getPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
