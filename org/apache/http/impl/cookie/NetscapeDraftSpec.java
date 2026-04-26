package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/NetscapeDraftSpec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NetscapeDraftSpec extends org.apache.http.impl.cookie.CookieSpecBase {

    // ========== ПОЛЯ ==========
    protected static final java.lang.String EXPIRES_PATTERN = "EEE, dd-MMM-yy HH:mm:ss z";
    private final java.lang.String[] datepatterns;

    // ========== МЕТОДЫ ==========

    public NetscapeDraftSpec(java.lang.String[] arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "EEE, dd-MMM-yy HH:mm:ss z", "path", "domain" и еще 4
        // Вызовы методов: org.apache.http.impl.cookie.CookieSpecBase.<init>, [Ljava.lang.String;.clone, org.apache.http.impl.cookie.BasicPathHandler.<init>, org.apache.http.impl.cookie.NetscapeDraftSpec.registerAttribHandler, org.apache.http.impl.cookie.NetscapeDomainHandler.<init> и другие...
        // Доступ к полям: org.apache.http.impl.cookie.NetscapeDraftSpec.datepatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NetscapeDraftSpec() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.cookie.NetscapeDraftSpec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List parse(org.apache.http.Header arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 90
        // Строковые константы: "Header", "Cookie origin", "Set-Cookie" и еще 3
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.cookie.NetscapeDraftHeaderParser.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List formatCookies(java.util.List arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "List of cookies", "Cookie", ": " и еще 2
        // Вызовы методов: org.apache.http.util.Args.notEmpty, java.util.List.size, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, java.util.List.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getVersion() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.Header getVersionHeader() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "netscape"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
