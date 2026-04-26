package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Exception$CompositeStreamException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Http2Exception$CompositeStreamException extends io.netty.handler.codec.http2.Http2Exception implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 7091134858213711015;
    private final java.util.List exceptions;

    // ========== МЕТОДЫ ==========

    public Http2Exception$CompositeStreamException(io.netty.handler.codec.http2.Http2Error arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.<init>, java.util.ArrayList.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception$ShutdownHint.NO_SHUTDOWN, io.netty.handler.codec.http2.Http2Exception$CompositeStreamException.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(io.netty.handler.codec.http2.Http2Exception$StreamException arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception$CompositeStreamException.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.iterator
        // Доступ к полям: io.netty.handler.codec.http2.Http2Exception$CompositeStreamException.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
