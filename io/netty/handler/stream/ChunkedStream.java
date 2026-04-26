package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChunkedStream implements io.netty.handler.stream.ChunkedInput {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_CHUNK_SIZE = 8192;
    private final java.io.PushbackInputStream field42;
    private final int chunkSize;
    private long offset;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public ChunkedStream(java.io.InputStream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.stream.ChunkedStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedStream(java.io.InputStream arg0, int arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "in", "chunkSize: ", " (expected: a positive integer..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.stream.ChunkedStream.in, io.netty.handler.stream.ChunkedStream.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long transferredBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedStream.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEndOfInput() throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.PushbackInputStream.read, java.io.PushbackInputStream.unread
        // Доступ к полям: io.netty.handler.stream.ChunkedStream.closed, io.netty.handler.stream.ChunkedStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.PushbackInputStream.close
        // Доступ к полям: io.netty.handler.stream.ChunkedStream.closed, io.netty.handler.stream.ChunkedStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.stream.ChunkedStream.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.handler.stream.ChunkedStream.isEndOfInput, java.io.PushbackInputStream.available, java.lang.Math.min, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.writeBytes и другие...
        // Доступ к полям: io.netty.handler.stream.ChunkedStream.in, io.netty.handler.stream.ChunkedStream.chunkSize, io.netty.handler.stream.ChunkedStream.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long length() {
        // Байткод инструкций: 2
        // Числовые константы: -1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long progress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedStream.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedStream.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedStream.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
