package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2PingFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2PingFrame implements io.netty.handler.codec.http2.Http2PingFrame {

    // ========== ПОЛЯ ==========
    private final long content;
    private final boolean ack;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2PingFrame(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2PingFrame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultHttp2PingFrame(long arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2PingFrame.content, io.netty.handler.codec.http2.DefaultHttp2PingFrame.ack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean ack() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2PingFrame.ack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String name() {
        // Байткод инструкций: 2
        // Строковые константы: "PING"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long content() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2PingFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.http2.Http2PingFrame.ack, io.netty.handler.codec.http2.Http2PingFrame.content
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2PingFrame.ack, io.netty.handler.codec.http2.DefaultHttp2PingFrame.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2PingFrame.ack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "(content=", ", ack="
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2PingFrame.content, io.netty.handler.codec.http2.DefaultHttp2PingFrame.ack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
