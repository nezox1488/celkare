package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2HeadersFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultHttp2HeadersFrame extends io.netty.handler.codec.http2.AbstractHttp2StreamFrame implements io.netty.handler.codec.http2.Http2HeadersFrame {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2Headers headers;
    private final boolean endStream;
    private final int padding;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2HeadersFrame(io.netty.handler.codec.http2.Http2Headers arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2HeadersFrame(io.netty.handler.codec.http2.Http2Headers arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2HeadersFrame(io.netty.handler.codec.http2.Http2Headers arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "headers"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2CodecUtil.verifyPadding
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.headers, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.endStream, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.DefaultHttp2HeadersFrame stream(io.netty.handler.codec.http2.Http2FrameStream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String name() {
        // Байткод инструкций: 2
        // Строковые константы: "HEADERS"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Headers headers() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEndStream() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.endStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int padding() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 30
        // Строковые константы: "(stream=", ", headers=", ", endStream=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.stream, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.headers, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.endStream, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.equals, java.lang.Object.equals
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.headers, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.endStream, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.hashCode, java.lang.Object.hashCode
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.headers, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.endStream, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http2.AbstractHttp2StreamFrame stream(io.netty.handler.codec.http2.Http2FrameStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2StreamFrame stream(io.netty.handler.codec.http2.Http2FrameStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
