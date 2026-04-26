package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/DefaultSpdySynStreamFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSpdySynStreamFrame extends io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame implements io.netty.handler.codec.spdy.SpdySynStreamFrame {

    // ========== ПОЛЯ ==========
    private int associatedStreamId;
    private byte priority;
    private boolean unidirectional;

    // ========== МЕТОДЫ ==========

    public DefaultSpdySynStreamFrame(int arg0, int arg1, byte arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultSpdySynStreamFrame(int arg0, int arg1, byte arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.<init>, io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.setAssociatedStreamId, io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.setPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.spdy.SpdySynStreamFrame setStreamId(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.setStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdySynStreamFrame setLast(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.setLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdySynStreamFrame setInvalid() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdyHeadersFrame.setInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int associatedStreamId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.associatedStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.spdy.SpdySynStreamFrame setAssociatedStreamId(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Associated-To-Stream-ID cannot..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.associatedStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte priority() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.spdy.SpdySynStreamFrame setPriority(byte arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Priority must be between 0 and..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.priority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isUnidirectional() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.unidirectional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.spdy.SpdySynStreamFrame setUnidirectional(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.unidirectional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 67
        // Строковые константы: "(last: ", "; unidirectional: ", "--> Stream-ID = " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.isLast, io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.isUnidirectional и другие...
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE, io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.associatedStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyHeadersFrame setInvalid() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.setInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyHeadersFrame setLast(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.setLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyHeadersFrame setStreamId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.setStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyStreamFrame setLast(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.setLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdyStreamFrame setStreamId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySynStreamFrame.setStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
