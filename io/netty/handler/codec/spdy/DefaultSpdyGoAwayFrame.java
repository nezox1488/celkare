package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/DefaultSpdyGoAwayFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSpdyGoAwayFrame implements io.netty.handler.codec.spdy.SpdyGoAwayFrame {

    // ========== ПОЛЯ ==========
    private int lastGoodStreamId;
    private io.netty.handler.codec.spdy.SpdySessionStatus status;

    // ========== МЕТОДЫ ==========

    public DefaultSpdyGoAwayFrame(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSpdyGoAwayFrame(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySessionStatus.valueOf, io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSpdyGoAwayFrame(int arg0, io.netty.handler.codec.spdy.SpdySessionStatus arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.setLastGoodStreamId, io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.setStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int lastGoodStreamId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.lastGoodStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.spdy.SpdyGoAwayFrame setLastGoodStreamId(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Last-good-stream-ID cannot be ..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.lastGoodStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdySessionStatus status() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyGoAwayFrame setStatus(io.netty.handler.codec.spdy.SpdySessionStatus arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "--> Last-good-stream-ID = ", "--> Status: "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.lastGoodStreamId, io.netty.handler.codec.spdy.DefaultSpdyGoAwayFrame.status
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
