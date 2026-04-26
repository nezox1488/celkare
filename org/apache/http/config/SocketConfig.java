package org.apache.http.config;

// Декомпилировано с демаппингом из: org/apache/http/config/SocketConfig.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SocketConfig implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.config.SocketConfig DEFAULT;
    private final int soTimeout;
    private final boolean soReuseAddress;
    private final int soLinger;
    private final boolean soKeepAlive;
    private final boolean tcpNoDelay;

    // ========== МЕТОДЫ ==========

    SocketConfig(int arg0, boolean arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.config.SocketConfig.soTimeout, org.apache.http.config.SocketConfig.soReuseAddress, org.apache.http.config.SocketConfig.soLinger, org.apache.http.config.SocketConfig.soKeepAlive, org.apache.http.config.SocketConfig.tcpNoDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSoTimeout() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.SocketConfig.soTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSoReuseAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.SocketConfig.soReuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getSoLinger() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.SocketConfig.soLinger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSoKeepAlive() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.SocketConfig.soKeepAlive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTcpNoDelay() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.SocketConfig.tcpNoDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected org.apache.http.config.SocketConfig clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: "[soTimeout=", ", soReuseAddress=", ", soLinger=" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.config.SocketConfig.soTimeout, org.apache.http.config.SocketConfig.soReuseAddress, org.apache.http.config.SocketConfig.soLinger, org.apache.http.config.SocketConfig.soKeepAlive, org.apache.http.config.SocketConfig.tcpNoDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.SocketConfig$Builder custom() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.config.SocketConfig$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.SocketConfig$Builder copy(org.apache.http.config.SocketConfig arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Socket config"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.config.SocketConfig$Builder.<init>, org.apache.http.config.SocketConfig.getSoTimeout, org.apache.http.config.SocketConfig$Builder.setSoTimeout, org.apache.http.config.SocketConfig.isSoReuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.config.SocketConfig.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
