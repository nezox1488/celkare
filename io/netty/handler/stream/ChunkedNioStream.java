package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedNioStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChunkedNioStream implements io.netty.handler.stream.ChunkedInput {

    // ========== ПОЛЯ ==========
    private final java.nio.channels.ReadableByteChannel field42;
    private final int chunkSize;
    private long offset;
    private final java.nio.ByteBuffer byteBuffer;

    // ========== МЕТОДЫ ==========

    public ChunkedNioStream(java.nio.channels.ReadableByteChannel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.stream.ChunkedNioStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedNioStream(java.nio.channels.ReadableByteChannel arg0, int arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "in", "chunkSize: ", " (expected: a positive integer..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.stream.ChunkedNioStream.in, io.netty.handler.stream.ChunkedNioStream.offset, io.netty.handler.stream.ChunkedNioStream.chunkSize, io.netty.handler.stream.ChunkedNioStream.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long transferredBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedNioStream.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEndOfInput() throws java.lang.Exception {
        // Байткод инструкций: 34
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.channels.ReadableByteChannel.isOpen, java.nio.channels.ReadableByteChannel.read
        // Доступ к полям: io.netty.handler.stream.ChunkedNioStream.byteBuffer, io.netty.handler.stream.ChunkedNioStream.in, io.netty.handler.stream.ChunkedNioStream.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.ReadableByteChannel.close
        // Доступ к полям: io.netty.handler.stream.ChunkedNioStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.stream.ChunkedNioStream.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 86
        // Вызовы методов: io.netty.handler.stream.ChunkedNioStream.isEndOfInput, java.nio.ByteBuffer.position, java.nio.channels.ReadableByteChannel.read, java.nio.ByteBuffer.flip, java.nio.ByteBuffer.remaining и другие...
        // Доступ к полям: io.netty.handler.stream.ChunkedNioStream.byteBuffer, io.netty.handler.stream.ChunkedNioStream.in, io.netty.handler.stream.ChunkedNioStream.offset, io.netty.handler.stream.ChunkedNioStream.chunkSize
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
        // Доступ к полям: io.netty.handler.stream.ChunkedNioStream.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedNioStream.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedNioStream.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
