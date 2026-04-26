package io.netty.channel.socket;

// Декомпилировано с демаппингом из: io/netty/channel/socket/InternetProtocolFamily.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum InternetProtocolFamily extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.channel.socket.InternetProtocolFamily IPv4;
    public static final io.netty.channel.socket.InternetProtocolFamily IPv6;
    private final java.lang.Class addressType;
    private final int addressNumber;
    private final java.net.InetAddress localHost;
    private static final io.netty.channel.socket.InternetProtocolFamily[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.channel.socket.InternetProtocolFamily[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.channel.socket.InternetProtocolFamily;.clone
        // Доступ к полям: io.netty.channel.socket.InternetProtocolFamily.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.socket.InternetProtocolFamily valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private InternetProtocolFamily(java.lang.String arg0, int arg1, java.lang.Class arg2, int arg3, java.net.InetAddress arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.channel.socket.InternetProtocolFamily.addressType, io.netty.channel.socket.InternetProtocolFamily.addressNumber, io.netty.channel.socket.InternetProtocolFamily.localHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class addressType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.InternetProtocolFamily.addressType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int addressNumber() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.InternetProtocolFamily.addressNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.net.InetAddress localhost() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.socket.InternetProtocolFamily.localHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.socket.InternetProtocolFamily method7(java.net.InetAddress arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "address ", " not supported"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.socket.InternetProtocolFamily.IPv4, io.netty.channel.socket.InternetProtocolFamily.IPv6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
