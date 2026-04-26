package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpMethod.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpMethod implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http.HttpMethod OPTIONS;
    public static final io.netty.handler.codec.http.HttpMethod GET;
    public static final io.netty.handler.codec.http.HttpMethod HEAD;
    public static final io.netty.handler.codec.http.HttpMethod POST;
    public static final io.netty.handler.codec.http.HttpMethod PUT;
    public static final io.netty.handler.codec.http.HttpMethod PATCH;
    public static final io.netty.handler.codec.http.HttpMethod DELETE;
    public static final io.netty.handler.codec.http.HttpMethod TRACE;
    public static final io.netty.handler.codec.http.HttpMethod CONNECT;
    private static final io.netty.handler.codec.http.HttpMethod$EnumNameMap methodMap;
    private final io.netty.util.AsciiString name;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http.HttpMethod valueOf(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http.HttpMethod$EnumNameMap.get, io.netty.handler.codec.http.HttpMethod.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpMethod.methodMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public HttpMethod(java.lang.String arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "name", "empty name", "invalid character in name"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.String.trim, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpMethod.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AsciiString.toString
        // Доступ к полям: io.netty.handler.codec.http.HttpMethod.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.AsciiString asciiName() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpMethod.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpMethod.name, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.HttpMethod.name, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AsciiString.toString
        // Доступ к полям: io.netty.handler.codec.http.HttpMethod.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(io.netty.handler.codec.http.HttpMethod arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpMethod.name, java.lang.String.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpMethod.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
