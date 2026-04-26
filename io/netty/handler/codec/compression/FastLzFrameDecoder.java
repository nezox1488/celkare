package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/FastLzFrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FastLzFrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.compression.FastLzFrameDecoder$State currentState;
    private final java.util.zip.Checksum checksum;
    private int chunkLength;
    private int originalLength;
    private boolean isCompressed;
    private boolean hasChecksum;
    private int currentChecksum;

    // ========== МЕТОДЫ ==========

    public FastLzFrameDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.FastLzFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastLzFrameDecoder(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.zip.Adler32.<init>, io.netty.handler.codec.compression.FastLzFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastLzFrameDecoder(java.util.zip.Checksum arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.compression.FastLzFrameDecoder$State.INIT_BLOCK, io.netty.handler.codec.compression.FastLzFrameDecoder.currentState, io.netty.handler.codec.compression.FastLzFrameDecoder.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 336
        // Строковые константы: "unexpected block identifier", "stream corrupted: originalLeng...", "stream corrupted: mismatching ..."
        // Числовые константы: 4607066
        // Вызовы методов: io.netty.handler.codec.compression.FastLzFrameDecoder$State.ordinal, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readUnsignedMedium, io.netty.handler.codec.compression.DecompressionException.<init>, io.netty.buffer.ByteBuf.readByte и другие...
        // Доступ к полям: io.netty.handler.codec.compression.FastLzFrameDecoder$1.$SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State, io.netty.handler.codec.compression.FastLzFrameDecoder.currentState, io.netty.handler.codec.compression.FastLzFrameDecoder.isCompressed, io.netty.handler.codec.compression.FastLzFrameDecoder.hasChecksum, io.netty.handler.codec.compression.FastLzFrameDecoder$State.INIT_BLOCK_PARAMS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
