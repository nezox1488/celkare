package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/DefaultSpdyWindowUpdateFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSpdyWindowUpdateFrame implements io.netty.handler.codec.spdy.SpdyWindowUpdateFrame {

    // ========== ПОЛЯ ==========
    private int streamId;
    private int deltaWindowSize;

    // ========== МЕТОДЫ ==========

    public DefaultSpdyWindowUpdateFrame(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.setStreamId, io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.setDeltaWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int streamId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.spdy.SpdyWindowUpdateFrame setStreamId(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Stream-ID cannot be negative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int deltaWindowSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.deltaWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.spdy.SpdyWindowUpdateFrame setDeltaWindowSize(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Delta-Window-Size must be posi..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.deltaWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "--> Stream-ID = ", "--> Delta-Window-Size = "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.streamId, io.netty.handler.codec.spdy.DefaultSpdyWindowUpdateFrame.deltaWindowSize
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
