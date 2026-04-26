package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpResponseDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpResponseDecoder extends io.netty.handler.codec.http.HttpObjectDecoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http.HttpResponseStatus UNKNOWN_STATUS;

    // ========== МЕТОДЫ ==========

    public HttpResponseDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpResponseDecoder(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpResponseDecoder(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpResponseDecoder(int arg0, int arg1, int arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.HttpMessage createMessage(java.lang.String[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.valueOf, java.lang.Integer.parseInt, io.netty.handler.codec.http.HttpResponseStatus.valueOf, io.netty.handler.codec.http.DefaultHttpResponse.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseDecoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.HttpMessage createInvalidMessage() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpResponse.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_0, io.netty.handler.codec.http.HttpResponseDecoder.UNKNOWN_STATUS, io.netty.handler.codec.http.HttpResponseDecoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isDecodingRequest() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
