package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HTTP.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class HTTP {

    // ========== ПОЛЯ ==========
    public static final int CR = 13;
    public static final int LF = 10;
    public static final int SP = 32;
    public static final int HT = 9;
    public static final java.lang.String TRANSFER_ENCODING = "Transfer-Encoding";
    public static final java.lang.String CONTENT_LEN = "Content-Length";
    public static final java.lang.String CONTENT_TYPE = "Content-Type";
    public static final java.lang.String CONTENT_ENCODING = "Content-Encoding";
    public static final java.lang.String EXPECT_DIRECTIVE = "Expect";
    public static final java.lang.String CONN_DIRECTIVE = "Connection";
    public static final java.lang.String TARGET_HOST = "Host";
    public static final java.lang.String USER_AGENT = "User-Agent";
    public static final java.lang.String DATE_HEADER = "Date";
    public static final java.lang.String SERVER_HEADER = "Server";
    public static final java.lang.String EXPECT_CONTINUE = "100-continue";
    public static final java.lang.String CONN_CLOSE = "Close";
    public static final java.lang.String CONN_KEEP_ALIVE = "Keep-Alive";
    public static final java.lang.String CHUNK_CODING = "chunked";
    public static final java.lang.String IDENTITY_CODING = "identity";
    public static final java.nio.charset.Charset DEF_CONTENT_CHARSET;
    public static final java.nio.charset.Charset DEF_PROTOCOL_CHARSET;
    public static final java.lang.String UTF_8 = "UTF-8";
    public static final java.lang.String UTF_16 = "UTF-16";
    public static final java.lang.String US_ASCII = "US-ASCII";
    public static final java.lang.String ASCII = "ASCII";
    public static final java.lang.String ISO_8859_1 = "ISO-8859-1";
    public static final java.lang.String DEFAULT_CONTENT_CHARSET = "ISO-8859-1";
    public static final java.lang.String DEFAULT_PROTOCOL_CHARSET = "US-ASCII";
    public static final java.lang.String OCTET_STREAM_TYPE = "application/octet-stream";
    public static final java.lang.String PLAIN_TEXT_TYPE = "text/plain";
    public static final java.lang.String CHARSET_PARAM = "; charset=";
    public static final java.lang.String DEFAULT_CONTENT_TYPE = "application/octet-stream";

    // ========== МЕТОДЫ ==========

    public static boolean isWhitespace(char arg0) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private HTTP() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
