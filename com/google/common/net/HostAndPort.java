package com.google.common.net;

// Декомпилировано с демаппингом из: com/google/common/net/HostAndPort.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class HostAndPort implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final int NO_PORT = -1;
    private final java.lang.String host;
    private final int port;
    private final boolean hasBracketlessColons;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    private HostAndPort(java.lang.String arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.net.HostAndPort.host, com.google.common.net.HostAndPort.port, com.google.common.net.HostAndPort.hasBracketlessColons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getHost() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.net.HostAndPort.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getHostText() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.net.HostAndPort.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasPort() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.net.HostAndPort.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getPort() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.net.HostAndPort.hasPort, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.net.HostAndPort.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPortOrDefault(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.net.HostAndPort.hasPort
        // Доступ к полям: com.google.common.net.HostAndPort.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.google.common.net.HostAndPort fromParts(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "Port out of range: %s", "Host has a port: %s"
        // Вызовы методов: com.google.common.net.HostAndPort.isValidPort, com.google.common.base.Preconditions.checkArgument, com.google.common.net.HostAndPort.fromString, com.google.common.net.HostAndPort.hasPort, com.google.common.net.HostAndPort.<init>
        // Доступ к полям: com.google.common.net.HostAndPort.host, com.google.common.net.HostAndPort.hasBracketlessColons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.net.HostAndPort fromHost(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Host has a port: %s"
        // Вызовы методов: com.google.common.net.HostAndPort.fromString, com.google.common.net.HostAndPort.hasPort, com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.net.HostAndPort fromString(java.lang.String arg0) {
        // Байткод инструкций: 113
        // Строковые константы: "[", "+", "Unparseable port number: %s" и еще 2
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.startsWith, com.google.common.net.HostAndPort.getHostAndPortFromBracketedHost, java.lang.String.indexOf, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] getHostAndPortFromBracketedHost(java.lang.String arg0) {
        // Байткод инструкций: 111
        // Строковые константы: "Bracketed host-port string mus...", "Invalid bracketed host/port: %...", "" и еще 2
        // Вызовы методов: java.lang.String.charAt, com.google.common.base.Preconditions.checkArgument, java.lang.String.indexOf, java.lang.String.lastIndexOf, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.net.HostAndPort withDefaultPort(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.net.HostAndPort.isValidPort, com.google.common.base.Preconditions.checkArgument, com.google.common.net.HostAndPort.hasPort, com.google.common.net.HostAndPort.<init>
        // Доступ к полям: com.google.common.net.HostAndPort.port, com.google.common.net.HostAndPort.host, com.google.common.net.HostAndPort.hasBracketlessColons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.net.HostAndPort requireBracketsForIPv6() {
        // Байткод инструкций: 14
        // Строковые константы: "Possible bracketless IPv6 lite..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.net.HostAndPort.hasBracketlessColons, com.google.common.net.HostAndPort.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.google.common.base.Objects.equal
        // Доступ к полям: com.google.common.net.HostAndPort.host, com.google.common.net.HostAndPort.port, com.google.common.net.HostAndPort.hasBracketlessColons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.Boolean.valueOf, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.net.HostAndPort.host, com.google.common.net.HostAndPort.port, com.google.common.net.HostAndPort.hasBracketlessColons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.indexOf, java.lang.StringBuilder.append, com.google.common.net.HostAndPort.hasPort
        // Доступ к полям: com.google.common.net.HostAndPort.host, com.google.common.net.HostAndPort.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isValidPort(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
