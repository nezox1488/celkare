package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketChunkedInput.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class WebSocketChunkedInput implements io.netty.handler.stream.ChunkedInput {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.stream.ChunkedInput input;
    private final int rsv;

    // ========== МЕТОДЫ ==========

    public WebSocketChunkedInput(io.netty.handler.stream.ChunkedInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketChunkedInput(io.netty.handler.stream.ChunkedInput arg0, int arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "input"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.input, io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.rsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEndOfInput() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.isEndOfInput
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.close
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketFrame readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.readChunk, io.netty.handler.stream.ChunkedInput.isEndOfInput, io.netty.handler.codec.http.websocketx.ContinuationWebSocketFrame.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.input, io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.rsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long length() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.length
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long progress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.progress
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketChunkedInput.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
