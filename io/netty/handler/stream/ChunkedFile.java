package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedFile.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ChunkedFile implements io.netty.handler.stream.ChunkedInput {

    // ========== ПОЛЯ ==========
    private final java.io.RandomAccessFile file;
    private final long startOffset;
    private final long endOffset;
    private final int chunkSize;
    private long offset;

    // ========== МЕТОДЫ ==========

    public ChunkedFile(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.stream.ChunkedFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedFile(java.io.File arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "r"
        // Вызовы методов: java.io.RandomAccessFile.<init>, io.netty.handler.stream.ChunkedFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedFile(java.io.RandomAccessFile arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.stream.ChunkedFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedFile(java.io.RandomAccessFile arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.RandomAccessFile.length, io.netty.handler.stream.ChunkedFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedFile(java.io.RandomAccessFile arg0, long arg1, long arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 86
        // Строковые константы: "file", "offset: ", " (expected: 0 or greater)" и еще 4
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.file, io.netty.handler.stream.ChunkedFile.startOffset, io.netty.handler.stream.ChunkedFile.offset, io.netty.handler.stream.ChunkedFile.endOffset, io.netty.handler.stream.ChunkedFile.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long startOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.startOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long endOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.endOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long currentOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEndOfInput() throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.RandomAccessFile.getChannel, java.nio.channels.FileChannel.isOpen
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.offset, io.netty.handler.stream.ChunkedFile.endOffset, io.netty.handler.stream.ChunkedFile.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.RandomAccessFile.close
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.stream.ChunkedFile.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Math.min, io.netty.buffer.ByteBufAllocator.heapBuffer, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, java.io.RandomAccessFile.readFully и другие...
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.offset, io.netty.handler.stream.ChunkedFile.endOffset, io.netty.handler.stream.ChunkedFile.chunkSize, io.netty.handler.stream.ChunkedFile.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long length() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.endOffset, io.netty.handler.stream.ChunkedFile.startOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long progress() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.stream.ChunkedFile.offset, io.netty.handler.stream.ChunkedFile.startOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object readChunk(io.netty.buffer.ByteBufAllocator arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedFile.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readChunk(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.stream.ChunkedFile.readChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
