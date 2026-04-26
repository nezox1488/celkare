package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/LzfDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LzfDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.compression.LzfDecoder$State currentState;
    private static final short MAGIC_NUMBER = 23126;
    private com.ning.compress.lzf.ChunkDecoder decoder;
    private com.ning.compress.BufferRecycler recycler;
    private int chunkLength;
    private int originalLength;
    private boolean isCompressed;

    // ========== МЕТОДЫ ==========

    public LzfDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.LzfDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LzfDecoder(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, com.ning.compress.lzf.util.ChunkDecoderFactory.safeInstance, com.ning.compress.lzf.util.ChunkDecoderFactory.optimalInstance, com.ning.compress.BufferRecycler.instance
        // Доступ к полям: io.netty.handler.codec.compression.LzfDecoder$State.INIT_BLOCK, io.netty.handler.codec.compression.LzfDecoder.currentState, io.netty.handler.codec.compression.LzfDecoder.decoder, io.netty.handler.codec.compression.LzfDecoder.recycler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 257
        // Строковые константы: "unexpected block identifier", "unknown type of chunk: %d (exp..."
        // Вызовы методов: io.netty.handler.codec.compression.LzfDecoder$State.ordinal, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.handler.codec.compression.DecompressionException.<init>, io.netty.buffer.ByteBuf.readByte и другие...
        // Доступ к полям: io.netty.handler.codec.compression.LzfDecoder$1.$SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State, io.netty.handler.codec.compression.LzfDecoder.currentState, io.netty.handler.codec.compression.LzfDecoder.isCompressed, io.netty.handler.codec.compression.LzfDecoder$State.DECOMPRESS_DATA, io.netty.handler.codec.compression.LzfDecoder$State.INIT_ORIGINAL_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
