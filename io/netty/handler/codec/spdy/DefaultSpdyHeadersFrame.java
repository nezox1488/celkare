package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/DefaultSpdyHeadersFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSpdyHeadersFrame extends io.netty.handler.codec.spdy.DefaultSpdyStreamFrame implements io.netty.handler.codec.spdy.SpdyHeadersFrame {

    // ========== ПОЛЯ ==========
    private boolean invalid;
    private boolean truncated;
    private final io.netty.handler.codec.spdy.SpdyHeaders headers;

    // ========== МЕТОДЫ ==========

    public DefaultSpdyHeadersFrame(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSpdyHeadersFrame(int arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.<init>, io.netty.handler.codec.spdy.DefaultSpdyHeaders.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.spdy.SpdyHeadersFrame setStreamId(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.setStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyHeadersFrame setLast(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyStreamFrame.setLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInvalid() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.invalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.spdy.SpdyHeadersFrame setInvalid() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.invalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isTruncated() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.truncated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.spdy.SpdyHeadersFrame setTruncated() {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.truncated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyHeaders headers() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 40
        // Строковые константы: "(last: ", "--> Stream-ID = ", "--> Headers:"
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.isLast, io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.streamId
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void appendHeaders(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "    ", ": "
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.headers, io.netty.handler.codec.spdy.SpdyHeaders.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.spdy.SpdyStreamFrame setLast(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.setLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyStreamFrame setStreamId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.setStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
