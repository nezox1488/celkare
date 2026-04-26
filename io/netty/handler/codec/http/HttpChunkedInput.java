package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpChunkedInput.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpChunkedInput implements io.netty.handler.stream.ChunkedInput {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.stream.ChunkedInput input;
    private final io.netty.handler.codec.http.LastHttpContent lastHttpContent;
    private boolean sentLastChunk;

    // ========== МЕТОДЫ ==========

    public HttpChunkedInput(io.netty.handler.stream.ChunkedInput arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpChunkedInput.input, io.netty.handler.codec.http.LastHttpContent.EMPTY_LAST_CONTENT, io.netty.handler.codec.http.HttpChunkedInput.lastHttpContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpChunkedInput(io.netty.handler.stream.ChunkedInput arg0, io.netty.handler.codec.http.LastHttpContent arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpChunkedInput.input, io.netty.handler.codec.http.HttpChunkedInput.lastHttpContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEndOfInput() throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.isEndOfInput
        // Доступ к полям: io.netty.handler.codec.http.HttpChunkedInput.input, io.netty.handler.codec.http.HttpChunkedInput.sentLastChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.close
        // Доступ к полям: io.netty.handler.codec.http.HttpChunkedInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpContent readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.http.HttpChunkedInput.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpContent readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.isEndOfInput, io.netty.handler.stream.ChunkedInput.readChunk, io.netty.handler.codec.http.DefaultHttpContent.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpChunkedInput.input, io.netty.handler.codec.http.HttpChunkedInput.sentLastChunk, io.netty.handler.codec.http.HttpChunkedInput.lastHttpContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long length() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.length
        // Доступ к полям: io.netty.handler.codec.http.HttpChunkedInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long progress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.progress
        // Доступ к полям: io.netty.handler.codec.http.HttpChunkedInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpChunkedInput.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpChunkedInput.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
