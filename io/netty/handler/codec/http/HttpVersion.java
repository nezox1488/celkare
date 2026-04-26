package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpVersion.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpVersion implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern VERSION_PATTERN;
    private static final java.lang.String HTTP_1_0_STRING = "HTTP/1.0";
    private static final java.lang.String HTTP_1_1_STRING = "HTTP/1.1";
    public static final io.netty.handler.codec.http.HttpVersion HTTP_1_0;
    public static final io.netty.handler.codec.http.HttpVersion HTTP_1_1;
    private final java.lang.String protocolName;
    private final int majorVersion;
    private final int minorVersion;
    private final java.lang.String text;
    private final boolean keepAliveDefault;
    private final byte[] bytes;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http.HttpVersion valueOf(java.lang.String arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "text", "text is empty (possibly HTTP/0..."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.trim, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http.HttpVersion.version0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.http.HttpVersion version0(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP/1.1", "HTTP/1.0"
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpVersion.HTTP_1_0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public HttpVersion(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 86
        // Строковые константы: "text", "empty text", "invalid version format: "
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.String.trim, java.lang.String.toUpperCase, java.lang.String.isEmpty и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.VERSION_PATTERN, io.netty.handler.codec.http.HttpVersion.protocolName, io.netty.handler.codec.http.HttpVersion.majorVersion, io.netty.handler.codec.http.HttpVersion.minorVersion, io.netty.handler.codec.http.HttpVersion.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpVersion(java.lang.String arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private HttpVersion(java.lang.String arg0, int arg1, int arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 109
        // Строковые константы: "protocolName", "empty protocolName", "invalid character in protocolN..." и еще 2
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.String.trim, java.lang.String.toUpperCase, java.lang.String.isEmpty и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.protocolName, io.netty.handler.codec.http.HttpVersion.majorVersion, io.netty.handler.codec.http.HttpVersion.minorVersion, io.netty.handler.codec.http.HttpVersion.text, io.netty.handler.codec.http.HttpVersion.keepAliveDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String protocolName() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.protocolName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int majorVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.majorVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int minorVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.minorVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String text() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isKeepAliveDefault() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.keepAliveDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.protocolName, java.lang.String.hashCode, io.netty.handler.codec.http.HttpVersion.majorVersion, io.netty.handler.codec.http.HttpVersion.minorVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.minorVersion, io.netty.handler.codec.http.HttpVersion.majorVersion, io.netty.handler.codec.http.HttpVersion.protocolName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.protocolName, java.lang.String.compareTo, io.netty.handler.codec.http.HttpVersion.majorVersion, io.netty.handler.codec.http.HttpVersion.minorVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void encode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.ByteBuf.writeCharSequence, io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.bytes, io.netty.handler.codec.http.HttpVersion.text, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
