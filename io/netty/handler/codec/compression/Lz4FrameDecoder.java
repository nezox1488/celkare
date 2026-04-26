package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Lz4FrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Lz4FrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.compression.Lz4FrameDecoder$State currentState;
    private net.jpountz.lz4.LZ4FastDecompressor decompressor;
    private io.netty.handler.codec.compression.ByteBufChecksum checksum;
    private int blockType;
    private int compressedLength;
    private int decompressedLength;
    private int currentChecksum;

    // ========== МЕТОДЫ ==========

    public Lz4FrameDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Lz4FrameDecoder(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: net.jpountz.lz4.LZ4Factory.fastestInstance, io.netty.handler.codec.compression.Lz4FrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Lz4FrameDecoder(net.jpountz.lz4.LZ4Factory arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Числовые константы: -1756908916
        // Вызовы методов: net.jpountz.xxhash.XXHashFactory.fastestInstance, net.jpountz.xxhash.XXHashFactory.newStreamingHash32, net.jpountz.xxhash.StreamingXXHash32.asChecksum, io.netty.handler.codec.compression.Lz4FrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Lz4FrameDecoder(net.jpountz.lz4.LZ4Factory arg0, java.util.zip.Checksum arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "factory"
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, java.lang.NullPointerException.<init>, net.jpountz.lz4.LZ4Factory.fastDecompressor, io.netty.handler.codec.compression.ByteBufChecksum.wrapChecksum
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameDecoder$State.INIT_BLOCK, io.netty.handler.codec.compression.Lz4FrameDecoder.currentState, io.netty.handler.codec.compression.Lz4FrameDecoder.decompressor, io.netty.handler.codec.compression.Lz4FrameDecoder.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 335
        // Строковые константы: "unexpected block identifier", "invalid compressedLength: %d (...", "invalid decompressedLength: %d..." и еще 3
        // Числовые константы: 5501767354678207339, 33554432, 33554432
        // Вызовы методов: io.netty.handler.codec.compression.Lz4FrameDecoder$State.ordinal, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readLong, io.netty.handler.codec.compression.DecompressionException.<init>, io.netty.buffer.ByteBuf.readByte и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameDecoder$1.$SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State, io.netty.handler.codec.compression.Lz4FrameDecoder.currentState, io.netty.handler.codec.compression.Lz4FrameDecoder$State.FINISHED, io.netty.handler.codec.compression.Lz4FrameDecoder.decompressor, io.netty.handler.codec.compression.Lz4FrameDecoder.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClosed() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.compression.Lz4FrameDecoder.currentState, io.netty.handler.codec.compression.Lz4FrameDecoder$State.FINISHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
