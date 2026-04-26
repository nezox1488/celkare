package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedNioFile.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChunkedNioFile implements io.netty.handler.stream.ChunkedInput {

    // ========== ПОЛЯ ==========
    private final java.nio.channels.FileChannel field42;
    private final long startOffset;
    private final long endOffset;
    private final int chunkSize;
    private long offset;

    // ========== МЕТОДЫ ==========

    public ChunkedNioFile(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, io.netty.handler.stream.ChunkedNioFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedNioFile(java.io.File arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, io.netty.handler.stream.ChunkedNioFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedNioFile(java.nio.channels.FileChannel arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.stream.ChunkedNioFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedNioFile(java.nio.channels.FileChannel arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.channels.FileChannel.size, io.netty.handler.stream.ChunkedNioFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedNioFile(java.nio.channels.FileChannel arg0, long arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 92
        // Строковые константы: "in", "offset: ", " (expected: 0 or greater)" и еще 4
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.in, io.netty.handler.stream.ChunkedNioFile.chunkSize, io.netty.handler.stream.ChunkedNioFile.startOffset, io.netty.handler.stream.ChunkedNioFile.offset, io.netty.handler.stream.ChunkedNioFile.endOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long startOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.startOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long endOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.endOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long currentOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEndOfInput() throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.channels.FileChannel.isOpen
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.offset, io.netty.handler.stream.ChunkedNioFile.endOffset, io.netty.handler.stream.ChunkedNioFile.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.FileChannel.close
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.stream.ChunkedNioFile.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Math.min, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.release и другие...
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.offset, io.netty.handler.stream.ChunkedNioFile.endOffset, io.netty.handler.stream.ChunkedNioFile.chunkSize, io.netty.handler.stream.ChunkedNioFile.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long length() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.endOffset, io.netty.handler.stream.ChunkedNioFile.startOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long progress() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.stream.ChunkedNioFile.offset, io.netty.handler.stream.ChunkedNioFile.startOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedNioFile.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedNioFile.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
