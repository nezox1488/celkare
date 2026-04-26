package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpRequestEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpRequestEncoder extends io.netty.handler.codec.http.HttpObjectEncoder {

    // ========== ПОЛЯ ==========
    private static final char SLASH = 47;
    private static final char QUESTION_MARK = 63;
    private static final int SLASH_AND_SPACE_SHORT = 12064;
    private static final int SPACE_SLASH_AND_SPACE_MEDIUM = 2109216;

    // ========== МЕТОДЫ ==========

    public HttpRequestEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectEncoder.acceptOutboundMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encodeInitialLine(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.http.HttpRequest arg1) throws java.lang.Exception {
        // Байткод инструкций: 95
        // Строковые константы: "://"
        // Числовые константы: 2109216
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.method, io.netty.handler.codec.http.HttpMethod.asciiName, io.netty.buffer.ByteBufUtil.copy, io.netty.handler.codec.http.HttpRequest.uri, java.lang.String.isEmpty и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encodeInitialLine(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.http.HttpMessage arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpRequestEncoder.encodeInitialLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
