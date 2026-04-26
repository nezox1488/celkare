package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/ContentType.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class ContentType implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7768694718232371896;
    public static final org.apache.http.entity.ContentType APPLICATION_ATOM_XML;
    public static final org.apache.http.entity.ContentType APPLICATION_FORM_URLENCODED;
    public static final org.apache.http.entity.ContentType APPLICATION_JSON;
    public static final org.apache.http.entity.ContentType APPLICATION_OCTET_STREAM;
    public static final org.apache.http.entity.ContentType APPLICATION_SVG_XML;
    public static final org.apache.http.entity.ContentType APPLICATION_XHTML_XML;
    public static final org.apache.http.entity.ContentType APPLICATION_XML;
    public static final org.apache.http.entity.ContentType MULTIPART_FORM_DATA;
    public static final org.apache.http.entity.ContentType TEXT_HTML;
    public static final org.apache.http.entity.ContentType TEXT_PLAIN;
    public static final org.apache.http.entity.ContentType TEXT_XML;
    public static final org.apache.http.entity.ContentType WILDCARD;
    public static final org.apache.http.entity.ContentType DEFAULT_TEXT;
    public static final org.apache.http.entity.ContentType DEFAULT_BINARY;
    private final java.lang.String mimeType;
    private final java.nio.charset.Charset charset;
    private final org.apache.http.NameValuePair[] params;

    // ========== МЕТОДЫ ==========

    ContentType(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.entity.ContentType.mimeType, org.apache.http.entity.ContentType.charset, org.apache.http.entity.ContentType.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ContentType(java.lang.String arg0, org.apache.http.NameValuePair[] arg1) throws java.nio.charset.UnsupportedCharsetException {
        // Байткод инструкций: 24
        // Строковые константы: "charset"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.entity.ContentType.getParameter, org.apache.http.util.TextUtils.isBlank, java.nio.charset.Charset.forName
        // Доступ к полям: org.apache.http.entity.ContentType.mimeType, org.apache.http.entity.ContentType.params, org.apache.http.entity.ContentType.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMimeType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.entity.ContentType.mimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.entity.ContentType.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getParameter(java.lang.String arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "Parameter name"
        // Вызовы методов: org.apache.http.util.Args.notEmpty, org.apache.http.NameValuePair.getName, java.lang.String.equalsIgnoreCase, org.apache.http.NameValuePair.getValue
        // Доступ к полям: org.apache.http.entity.ContentType.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 39
        // Строковые константы: "; ", "; charset="
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.BasicHeaderValueFormatter.formatParameters, java.nio.charset.Charset.name, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.entity.ContentType.mimeType, org.apache.http.entity.ContentType.params, org.apache.http.message.BasicHeaderValueFormatter.INSTANCE, org.apache.http.entity.ContentType.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean valid(java.lang.String arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.http.entity.ContentType create(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "MIME type", "MIME type may not contain rese..."
        // Вызовы методов: org.apache.http.util.Args.notBlank, java.lang.String.toLowerCase, org.apache.http.entity.ContentType.valid, org.apache.http.util.Args.check, org.apache.http.entity.ContentType.<init>
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.entity.ContentType create(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.entity.ContentType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.entity.ContentType create(java.lang.String arg0, java.lang.String arg1) throws java.nio.charset.UnsupportedCharsetException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.util.TextUtils.isBlank, java.nio.charset.Charset.forName, org.apache.http.entity.ContentType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.http.entity.ContentType create(org.apache.http.HeaderElement arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.http.HeaderElement.getName, org.apache.http.HeaderElement.getParameters, org.apache.http.entity.ContentType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.entity.ContentType parse(java.lang.String arg0) throws org.apache.http.ParseException, java.nio.charset.UnsupportedCharsetException {
        // Байткод инструкций: 46
        // Строковые константы: "Content type", "Invalid content type: "
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.ParserCursor.<init>
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.entity.ContentType get(org.apache.http.HttpEntity arg0) throws org.apache.http.ParseException, java.nio.charset.UnsupportedCharsetException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.HttpEntity.getContentType, org.apache.http.Header.getElements, org.apache.http.entity.ContentType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.entity.ContentType getOrDefault(org.apache.http.HttpEntity arg0) throws org.apache.http.ParseException, java.nio.charset.UnsupportedCharsetException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.entity.ContentType.get
        // Доступ к полям: org.apache.http.entity.ContentType.DEFAULT_TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.entity.ContentType withCharset(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.entity.ContentType.getMimeType, org.apache.http.entity.ContentType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.entity.ContentType withCharset(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.entity.ContentType.getMimeType, org.apache.http.entity.ContentType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
