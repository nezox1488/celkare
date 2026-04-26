package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/SnappyFrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SnappyFrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private static final int SNAPPY_IDENTIFIER_LEN = 6;
    private static final int MAX_UNCOMPRESSED_DATA_SIZE = 65540;
    private final io.netty.handler.codec.compression.Snappy snappy;
    private final boolean validateChecksums;
    private boolean started;
    private boolean corrupted;

    // ========== МЕТОДЫ ==========

    public SnappyFrameDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.SnappyFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SnappyFrameDecoder(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.handler.codec.compression.Snappy.<init>
        // Доступ к полям: io.netty.handler.codec.compression.SnappyFrameDecoder.snappy, io.netty.handler.codec.compression.SnappyFrameDecoder.validateChecksums
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 337
        // Строковые константы: "Unexpected length of stream id...", "Received RESERVED_SKIPPABLE ta...", "Found reserved unskippable chu..." и еще 3
        // Числовые константы: 65540
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getUnsignedByte, io.netty.handler.codec.compression.SnappyFrameDecoder.mapChunkType и другие...
        // Доступ к полям: io.netty.handler.codec.compression.SnappyFrameDecoder.corrupted, io.netty.handler.codec.compression.SnappyFrameDecoder$1.$SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType, io.netty.handler.codec.compression.SnappyFrameDecoder.started, io.netty.handler.codec.compression.SnappyFrameDecoder.validateChecksums, io.netty.handler.codec.compression.SnappyFrameDecoder.snappy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkByte(byte arg0, byte arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "Unexpected stream identifier c..."
        // Вызовы методов: io.netty.handler.codec.compression.DecompressionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType mapChunkType(byte arg0) {
        // Байткод инструкций: 27
        // Доступ к полям: io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType.COMPRESSED_DATA, io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType.UNCOMPRESSED_DATA, io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType.STREAM_IDENTIFIER, io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType.RESERVED_SKIPPABLE, io.netty.handler.codec.compression.SnappyFrameDecoder$ChunkType.RESERVED_UNSKIPPABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
