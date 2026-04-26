package io.netty.channel.unix;

// Декомпилировано с демаппингом из: io/netty/channel/unix/DomainSocketAddress.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DomainSocketAddress extends java.net.SocketAddress {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6934618000832236893;
    private final java.lang.String socketPath;

    // ========== МЕТОДЫ ==========

    public DomainSocketAddress(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "socketPath"
        // Вызовы методов: java.net.SocketAddress.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.unix.DomainSocketAddress.socketPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DomainSocketAddress(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.File.getPath, io.netty.channel.unix.DomainSocketAddress.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String path() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.unix.DomainSocketAddress.socketPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.unix.DomainSocketAddress.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: io.netty.channel.unix.DomainSocketAddress.socketPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: io.netty.channel.unix.DomainSocketAddress.socketPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
