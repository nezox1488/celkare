package org.apache.http.params;

// Декомпилировано с демаппингом из: org/apache/http/params/HttpProtocolParams.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class HttpProtocolParams implements org.apache.http.params.CoreProtocolPNames {

    // ========== МЕТОДЫ ==========

    private HttpProtocolParams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getHttpElementCharset(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "HTTP parameters", "http.protocol.element-charset"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter, java.nio.charset.Charset.name
        // Доступ к полям: org.apache.http.protocol.HTTP.DEF_PROTOCOL_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setHttpElementCharset(org.apache.http.params.HttpParams arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.protocol.element-charset"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getContentCharset(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "HTTP parameters", "http.protocol.content-charset"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter, java.nio.charset.Charset.name
        // Доступ к полям: org.apache.http.protocol.HTTP.DEF_CONTENT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setContentCharset(org.apache.http.params.HttpParams arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.protocol.content-charset"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.ProtocolVersion getVersion(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP parameters", "http.protocol.version"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter
        // Доступ к полям: org.apache.http.HttpVersion.HTTP_1_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setVersion(org.apache.http.params.HttpParams arg0, org.apache.http.ProtocolVersion arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.protocol.version"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getUserAgent(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.useragent"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setUserAgent(org.apache.http.params.HttpParams arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.useragent"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean useExpectContinue(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP parameters", "http.protocol.expect-continue"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setUseExpectContinue(org.apache.http.params.HttpParams arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.protocol.expect-continue"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setBooleanParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.charset.CodingErrorAction getMalformedInputAction(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP parameters", "http.malformed.input.action"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter
        // Доступ к полям: java.nio.charset.CodingErrorAction.REPORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMalformedInputAction(org.apache.http.params.HttpParams arg0, java.nio.charset.CodingErrorAction arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.malformed.input.action"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.charset.CodingErrorAction getUnmappableInputAction(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP parameters", "http.unmappable.input.action"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getParameter
        // Доступ к полям: java.nio.charset.CodingErrorAction.REPORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setUnmappableInputAction(org.apache.http.params.HttpParams arg0, java.nio.charset.CodingErrorAction arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP parameters", "http.unmappable.input.action"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.setParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
