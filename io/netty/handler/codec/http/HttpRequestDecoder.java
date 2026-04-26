package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpRequestDecoder extends io.netty.handler.codec.http.HttpObjectDecoder {

    // ========== МЕТОДЫ ==========

    public HttpRequestDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRequestDecoder(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRequestDecoder(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpRequestDecoder(int arg0, int arg1, int arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.HttpMessage createMessage(java.lang.String[] arg0) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.valueOf, io.netty.handler.codec.http.HttpMethod.valueOf, io.netty.handler.codec.http.DefaultHttpRequest.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpRequestDecoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.HttpMessage createInvalidMessage() {
        // Байткод инструкций: 9
        // Строковые константы: "/bad-request"
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpRequest.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_0, io.netty.handler.codec.http.HttpMethod.GET, io.netty.handler.codec.http.HttpRequestDecoder.validateHeaders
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
