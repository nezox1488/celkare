package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/BestMatchSpec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BestMatchSpec implements org.apache.http.cookie.CookieSpec {

    // ========== ПОЛЯ ==========
    private final java.lang.String[] datepatterns;
    private final boolean oneHeader;
    private org.apache.http.impl.cookie.RFC2965Spec strict;
    private org.apache.http.impl.cookie.RFC2109Spec obsoleteStrict;
    private org.apache.http.impl.cookie.BrowserCompatSpec compat;

    // ========== МЕТОДЫ ==========

    public BestMatchSpec(java.lang.String[] arg0, boolean arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, [Ljava.lang.String;.clone
        // Доступ к полям: org.apache.http.impl.cookie.BestMatchSpec.datepatterns, org.apache.http.impl.cookie.BestMatchSpec.oneHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BestMatchSpec() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.cookie.BestMatchSpec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.http.impl.cookie.RFC2965Spec getStrict() {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.cookie.RFC2965Spec.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BestMatchSpec.strict, org.apache.http.impl.cookie.BestMatchSpec.datepatterns, org.apache.http.impl.cookie.BestMatchSpec.oneHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.impl.cookie.RFC2109Spec getObsoleteStrict() {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.cookie.RFC2109Spec.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BestMatchSpec.obsoleteStrict, org.apache.http.impl.cookie.BestMatchSpec.datepatterns, org.apache.http.impl.cookie.BestMatchSpec.oneHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.impl.cookie.BrowserCompatSpec getCompat() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.cookie.BrowserCompatSpec.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BestMatchSpec.compat, org.apache.http.impl.cookie.BestMatchSpec.datepatterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List parse(org.apache.http.Header arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 135
        // Строковые константы: "Header", "Cookie origin", "version" и еще 3
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.Header.getElements, org.apache.http.HeaderElement.getParameterByName, org.apache.http.FormattedHeader.getBuffer, org.apache.http.FormattedHeader.getValuePos и другие...
        // Доступ к полям: org.apache.http.impl.cookie.NetscapeDraftHeaderParser.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 35
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.Cookie.getVersion, org.apache.http.impl.cookie.BestMatchSpec.getStrict, org.apache.http.impl.cookie.RFC2965Spec.validate, org.apache.http.impl.cookie.BestMatchSpec.getObsoleteStrict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.Cookie.getVersion, org.apache.http.impl.cookie.BestMatchSpec.getStrict, org.apache.http.impl.cookie.RFC2965Spec.match, org.apache.http.impl.cookie.BestMatchSpec.getObsoleteStrict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List formatCookies(java.util.List arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "List of cookies"
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.cookie.Cookie.getVersion и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.cookie.BestMatchSpec.getStrict, org.apache.http.impl.cookie.RFC2965Spec.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.Header getVersionHeader() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.cookie.BestMatchSpec.getStrict, org.apache.http.impl.cookie.RFC2965Spec.getVersionHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "best-match"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
