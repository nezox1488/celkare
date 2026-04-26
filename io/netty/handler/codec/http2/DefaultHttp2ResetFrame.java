package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2ResetFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultHttp2ResetFrame extends io.netty.handler.codec.http2.AbstractHttp2StreamFrame implements io.netty.handler.codec.http2.Http2ResetFrame {

    // ========== ПОЛЯ ==========
    private final long errorCode;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2ResetFrame(io.netty.handler.codec.http2.Http2Error arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "error"
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2Error.code
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2ResetFrame(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.DefaultHttp2ResetFrame stream(io.netty.handler.codec.http2.Http2FrameStream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String name() {
        // Байткод инструкций: 2
        // Строковые константы: "RST_STREAM"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long errorCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "(stream=", ", errorCode="
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.http2.DefaultHttp2ResetFrame.stream, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.equals
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.AbstractHttp2StreamFrame.hashCode
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http2.AbstractHttp2StreamFrame stream(io.netty.handler.codec.http2.Http2FrameStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2StreamFrame stream(io.netty.handler.codec.http2.Http2FrameStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ResetFrame.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
