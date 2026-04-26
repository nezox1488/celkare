package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/RFC2965PortAttributeHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RFC2965PortAttributeHandler implements org.apache.http.cookie.CookieAttributeHandler {

    // ========== МЕТОДЫ ==========

    public RFC2965PortAttributeHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int[] parsePortAttribute(java.lang.String arg0) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 56
        // Строковые константы: ",", "Invalid Port attribute.", "Invalid Port attribute: "
        // Вызовы методов: java.util.StringTokenizer.<init>, java.util.StringTokenizer.countTokens, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken, java.lang.String.trim и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean portMatch(int arg0, int[] arg1) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 24
        // Строковые константы: "Cookie"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.trim, java.lang.String.length, org.apache.http.impl.cookie.RFC2965PortAttributeHandler.parsePortAttribute, org.apache.http.cookie.SetCookie2.setPorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 31
        // Строковые константы: "Cookie", "Cookie origin", "port" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.CookieOrigin.getPort, org.apache.http.cookie.ClientCookie.containsAttribute, org.apache.http.cookie.Cookie.getPorts, org.apache.http.impl.cookie.RFC2965PortAttributeHandler.portMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Cookie", "Cookie origin", "port"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.CookieOrigin.getPort, org.apache.http.cookie.ClientCookie.containsAttribute, org.apache.http.cookie.Cookie.getPorts, org.apache.http.impl.cookie.RFC2965PortAttributeHandler.portMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
