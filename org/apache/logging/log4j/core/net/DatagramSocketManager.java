package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/DatagramSocketManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DatagramSocketManager extends org.apache.logging.log4j.core.net.AbstractSocketManager {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.net.DatagramSocketManager$DatagramSocketManagerFactory FACTORY;

    // ========== МЕТОДЫ ==========

    protected DatagramSocketManager(java.lang.String arg0, java.io.OutputStream arg1, java.net.InetAddress arg2, java.lang.String arg3, int arg4, org.apache.logging.log4j.core.Layout arg5, int arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.net.AbstractSocketManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.net.DatagramSocketManager getSocketManager(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.Layout arg2, int arg3) {
        // Байткод инструкций: 40
        // Строковые константы: "A host name is required", "A port value is required", "UDP:"
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.net.DatagramSocketManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 18
        // Строковые константы: "protocol", "udp", "direction" и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.net.AbstractSocketManager.getContentFormat, java.util.HashMap.<init>, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.net.DatagramSocketManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
