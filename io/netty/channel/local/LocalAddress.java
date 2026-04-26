package io.netty.channel.local;

// Декомпилировано с демаппингом из: io/netty/channel/local/LocalAddress.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class LocalAddress extends java.net.SocketAddress implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 4644331421130916435;
    public static final io.netty.channel.local.LocalAddress ANY;
    private final java.lang.String field4;
    private final java.lang.String strVal;

    // ========== МЕТОДЫ ==========

    LocalAddress(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "local:E"
        // Числовые константы: 4294967295, 4294967296
        // Вызовы методов: java.net.SocketAddress.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.hashCode, java.lang.Long.toHexString
        // Доступ к полям: io.netty.channel.local.LocalAddress.id, io.netty.channel.local.LocalAddress.strVal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocalAddress(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "id", "empty id", "local:"
        // Вызовы методов: java.net.SocketAddress.<init>, java.lang.NullPointerException.<init>, java.lang.String.trim, java.lang.String.toLowerCase, java.lang.String.isEmpty
        // Доступ к полям: io.netty.channel.local.LocalAddress.id, io.netty.channel.local.LocalAddress.strVal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String method10() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalAddress.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: io.netty.channel.local.LocalAddress.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: io.netty.channel.local.LocalAddress.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.channel.local.LocalAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.compareTo
        // Доступ к полям: io.netty.channel.local.LocalAddress.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalAddress.strVal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.local.LocalAddress.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
