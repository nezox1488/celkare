package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/DefaultSpdyRstStreamFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSpdyRstStreamFrame extends io.netty.handler.codec.spdy.DefaultSpdyStreamFrame implements io.netty.handler.codec.spdy.SpdyRstStreamFrame {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.spdy.SpdyStreamStatus status;

    // ========== МЕТОДЫ ==========

    public DefaultSpdyRstStreamFrame(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyStreamStatus.valueOf, io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSpdyRstStreamFrame(int arg0, io.netty.handler.codec.spdy.SpdyStreamStatus arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.<init>, io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.setStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.spdy.SpdyRstStreamFrame setStreamId(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.setStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyRstStreamFrame setLast(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.setLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyStreamStatus status() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyRstStreamFrame setStatus(io.netty.handler.codec.spdy.SpdyStreamStatus arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "--> Stream-ID = ", "--> Status: "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.streamId, io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.status
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyStreamFrame setLast(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.setLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyStreamFrame setStreamId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.setStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
