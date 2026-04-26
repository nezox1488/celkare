package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/SnappyFrameEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SnappyFrameEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private static final int MIN_COMPRESSIBLE_LENGTH = 18;
    private static final byte[] STREAM_START;
    private final io.netty.handler.codec.compression.Snappy snappy;
    private boolean started;

    // ========== МЕТОДЫ ==========

    public SnappyFrameEncoder() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, io.netty.handler.codec.compression.Snappy.<init>
        // Доступ к полям: io.netty.handler.codec.compression.SnappyFrameEncoder.snappy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 93
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.writeBytes, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readSlice и другие...
        // Доступ к полям: io.netty.handler.codec.compression.SnappyFrameEncoder.started, io.netty.handler.codec.compression.SnappyFrameEncoder.STREAM_START, io.netty.handler.codec.compression.SnappyFrameEncoder.snappy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeUnencodedChunk(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.compression.SnappyFrameEncoder.writeChunkLength, io.netty.handler.codec.compression.SnappyFrameEncoder.calculateAndWriteChecksum, io.netty.buffer.ByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setChunkLength(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "compressed data too large: "
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.compression.CompressionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeChunkLength(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.writeMediumLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void calculateAndWriteChecksum(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.compression.Snappy.calculateChecksum, io.netty.buffer.ByteBuf.writeIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.SnappyFrameEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
