package io.netty.handler.codec.http.cookie;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cookie/DefaultCookie.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultCookie implements io.netty.handler.codec.http.cookie.Cookie {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private java.lang.String value;
    private boolean wrap;
    private java.lang.String domain;
    private java.lang.String path;
    private long maxAge;
    private boolean secure;
    private boolean httpOnly;

    // ========== МЕТОДЫ ==========

    public DefaultCookie(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "name", "empty name"
        // Числовые константы: -9223372036854775808
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.String.trim, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.maxAge, io.netty.handler.codec.http.cookie.DefaultCookie.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String value() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "value"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean wrap() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setWrap(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String domain() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDomain(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "domain"
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieUtil.validateAttributeValue
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String path() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPath(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "path"
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieUtil.validateAttributeValue
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long maxAge() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.maxAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setMaxAge(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.maxAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSecure() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSecure(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.secure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isHttpOnly() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.httpOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setHttpOnly(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.cookie.DefaultCookie.httpOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.cookie.DefaultCookie.name, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.handler.codec.http.cookie.DefaultCookie.name, io.netty.handler.codec.http.cookie.Cookie.name, java.lang.String.equals, io.netty.handler.codec.http.cookie.DefaultCookie.path, io.netty.handler.codec.http.cookie.Cookie.path и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.http.cookie.Cookie arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: io.netty.handler.codec.http.cookie.DefaultCookie.name, io.netty.handler.codec.http.cookie.Cookie.name, java.lang.String.compareTo, io.netty.handler.codec.http.cookie.DefaultCookie.path, io.netty.handler.codec.http.cookie.Cookie.path и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.String validateValue(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieUtil.validateAttributeValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 66
        // Строковые константы: ", domain=", ", path=", ", maxAge=" и еще 2
        // Вызовы методов: io.netty.handler.codec.http.cookie.CookieUtil.stringBuilder, io.netty.handler.codec.http.cookie.DefaultCookie.name, java.lang.StringBuilder.append, io.netty.handler.codec.http.cookie.DefaultCookie.value, io.netty.handler.codec.http.cookie.DefaultCookie.domain и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.cookie.DefaultCookie.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
