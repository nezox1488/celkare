package io.netty.handler.codec.http.cookie;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cookie/ServerCookieEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ServerCookieEncoder extends io.netty.handler.codec.http.cookie.CookieEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http.cookie.ServerCookieEncoder STRICT;
    public static final io.netty.handler.codec.http.cookie.ServerCookieEncoder LAX;

    // ========== МЕТОДЫ ==========

    private ServerCookieEncoder(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String encode(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.cookie.DefaultCookie.<init>, io.netty.handler.codec.http.cookie.ServerCookieEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(io.netty.handler.codec.http.cookie.Cookie arg0) {
        // Байткод инструкций: 112
        // Строковые константы: "cookie", "", "Max-Age" и еще 5
        // Числовые константы: -9223372036854775808, 1000
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.cookie.Cookie.name, io.netty.handler.codec.http.cookie.Cookie.value, io.netty.handler.codec.http.cookie.ServerCookieEncoder.validateCookie, io.netty.handler.codec.http.cookie.CookieUtil.stringBuilder и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List dedup(java.util.List arg0, java.util.Map arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.List.size, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List encode(io.netty.handler.codec.http.cookie.Cookie[] arg0) {
        // Байткод инструкций: 80
        // Строковые константы: "cookies"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collections.emptyList, java.util.ArrayList.<init>, java.util.HashMap.<init>, io.netty.handler.codec.http.cookie.ServerCookieEncoder.encode и другие...
        // Доступ к полям: io.netty.handler.codec.http.cookie.ServerCookieEncoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List encode(java.util.Collection arg0) {
        // Байткод инструкций: 82
        // Строковые константы: "cookies"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collection.isEmpty, java.util.Collections.emptyList, java.util.Collection.size, java.util.ArrayList.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.cookie.ServerCookieEncoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List encode(java.lang.Iterable arg0) {
        // Байткод инструкций: 103
        // Строковые константы: "cookies"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Collections.emptyList, java.util.ArrayList.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.cookie.ServerCookieEncoder.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
