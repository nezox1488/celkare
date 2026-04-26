package org.apache.http.client.params;

// Декомпилировано с демаппингом из: org/apache/http/client/params/HttpClientParams.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpClientParams {

    // ========== МЕТОДЫ ==========

    private HttpClientParams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isRedirecting(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.protocol.handle-redirects"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setRedirecting(org.apache.http.params.HttpParams arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.protocol.handle-redirects"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isAuthenticating(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.protocol.handle-authentic..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setAuthenticating(org.apache.http.params.HttpParams arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.protocol.handle-authentic..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getCookiePolicy(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP parameters", "http.protocol.cookie-policy", "best-match"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setCookiePolicy(org.apache.http.params.HttpParams arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.protocol.cookie-policy"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setConnectionManagerTimeout(org.apache.http.params.HttpParams arg0, long arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.conn-manager.timeout"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setLongParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long getConnectionManagerTimeout(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "HTTP parameters", "http.conn-manager.timeout"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter, java.lang.Long.longValue, org.apache.http.params.HttpConnectionParams.getConnectionTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
