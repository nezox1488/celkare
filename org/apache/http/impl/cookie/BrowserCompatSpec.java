package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/BrowserCompatSpec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BrowserCompatSpec extends org.apache.http.impl.cookie.CookieSpecBase {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] DEFAULT_DATE_PATTERNS;
    private final java.lang.String[] datepatterns;

    // ========== МЕТОДЫ ==========

    public BrowserCompatSpec(java.lang.String[] arg0, org.apache.http.impl.cookie.BrowserCompatSpecFactory$SecurityLevel arg1) {
        // Байткод инструкций: 83
        // Строковые константы: "path", "path", "Unknown security level" и еще 6
        // Вызовы методов: org.apache.http.impl.cookie.CookieSpecBase.<init>, [Ljava.lang.String;.clone, org.apache.http.impl.cookie.BrowserCompatSpecFactory$SecurityLevel.ordinal, org.apache.http.impl.cookie.BasicPathHandler.<init>, org.apache.http.impl.cookie.BrowserCompatSpec.registerAttribHandler и другие...
        // Доступ к полям: org.apache.http.impl.cookie.BrowserCompatSpec.datepatterns, org.apache.http.impl.cookie.BrowserCompatSpec.DEFAULT_DATE_PATTERNS, org.apache.http.impl.cookie.BrowserCompatSpec$2.$SwitchMap$org$apache$http$impl$cookie$BrowserCompatSpecFactory$SecurityLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BrowserCompatSpec(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.cookie.BrowserCompatSpec.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BrowserCompatSpecFactory$SecurityLevel.SECURITYLEVEL_DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BrowserCompatSpec() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.cookie.BrowserCompatSpec.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BrowserCompatSpecFactory$SecurityLevel.SECURITYLEVEL_DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List parse(org.apache.http.Header arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 139
        // Строковые константы: "Header", "Cookie origin", "Set-Cookie" и еще 5
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.cookie.NetscapeDraftHeaderParser.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isQuoteEnclosed(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: """, """
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.endsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List formatCookies(java.util.List arg0) {
        // Байткод инструкций: 89
        // Строковые константы: "List of cookies", "Cookie", ": " и еще 2
        // Вызовы методов: org.apache.http.util.Args.notEmpty, java.util.List.size, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, java.util.List.get и другие...
        // Доступ к полям: org.apache.http.message.BasicHeaderValueFormatter.INSTANCE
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
        // Строковые константы: "compatibility"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
