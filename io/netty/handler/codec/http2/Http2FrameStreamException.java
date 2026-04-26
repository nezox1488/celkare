package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameStreamException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Http2FrameStreamException extends java.lang.Exception {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4407186173493887044;
    private final io.netty.handler.codec.http2.Http2Error error;
    private final io.netty.handler.codec.http2.Http2FrameStream stream;

    // ========== МЕТОДЫ ==========

    public Http2FrameStreamException(io.netty.handler.codec.http2.Http2FrameStream arg0, io.netty.handler.codec.http2.Http2Error arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 18
        // Строковые константы: "stream", "error"
        // Вызовы методов: java.lang.Throwable.getMessage, java.lang.Exception.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameStreamException.stream, io.netty.handler.codec.http2.Http2FrameStreamException.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Error error() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameStreamException.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameStream stream() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameStreamException.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
