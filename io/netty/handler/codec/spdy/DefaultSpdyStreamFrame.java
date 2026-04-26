package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/DefaultSpdyStreamFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class DefaultSpdyStreamFrame implements io.netty.handler.codec.spdy.SpdyStreamFrame {

    // ========== ПОЛЯ ==========
    private int streamId;
    private boolean last;

    // ========== МЕТОДЫ ==========

    protected DefaultSpdyStreamFrame(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.setStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int streamId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.spdy.SpdyStreamFrame setStreamId(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Stream-ID must be positive: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLast() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.spdy.SpdyStreamFrame setLast(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
