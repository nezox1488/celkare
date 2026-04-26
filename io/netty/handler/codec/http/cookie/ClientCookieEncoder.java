package io.netty.handler.codec.http.cookie;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cookie/ClientCookieEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ClientCookieEncoder extends io.netty.handler.codec.http.cookie.CookieEncoder {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http.cookie.ClientCookieEncoder STRICT;
    public static final io.netty.handler.codec.http.cookie.ClientCookieEncoder LAX;
    private static final java.util.Comparator COOKIE_COMPARATOR;

    // ========== МЕТОДЫ ==========

    private ClientCookieEncoder(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String encode(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.cookie.DefaultCookie.<init>, io.netty.handler.codec.http.cookie.ClientCookieEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(io.netty.handler.codec.http.cookie.Cookie arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "cookie"
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieUtil.stringBuilder, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.cookie.ClientCookieEncoder.encode, io.netty.handler.codec.http.cookie.CookieUtil.stripTrailingSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(io.netty.handler.codec.http.cookie.Cookie[] arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "cookies"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http.cookie.CookieUtil.stringBuilder, io.netty.handler.codec.http.cookie.ClientCookieEncoder.encode, java.util.Arrays.copyOf, java.util.Arrays.sort и другие...
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieEncoder.strict, io.netty.handler.codec.http.cookie.ClientCookieEncoder.COOKIE_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.util.Collection arg0) {
        // Байткод инструкций: 81
        // Строковые константы: "cookies"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collection.isEmpty, io.netty.handler.codec.http.cookie.CookieUtil.stringBuilder, java.util.Collection.size, java.util.Collection.iterator и другие...
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieEncoder.strict, io.netty.handler.codec.http.cookie.ClientCookieEncoder.COOKIE_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.Iterable arg0) {
        // Байткод инструкций: 96
        // Строковые константы: "cookies"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Iterable.iterator, java.util.Iterator.hasNext, io.netty.handler.codec.http.cookie.CookieUtil.stringBuilder, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.handler.codec.http.cookie.ClientCookieEncoder.strict, io.netty.handler.codec.http.cookie.ClientCookieEncoder.COOKIE_COMPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void encode(java.lang.StringBuilder arg0, io.netty.handler.codec.http.cookie.Cookie arg1) {
        // Байткод инструкций: 32
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.codec.http.cookie.Cookie.name, io.netty.handler.codec.http.cookie.Cookie.value, io.netty.handler.codec.http.cookie.ClientCookieEncoder.validateCookie, io.netty.handler.codec.http.cookie.Cookie.wrap, io.netty.handler.codec.http.cookie.CookieUtil.addQuoted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
