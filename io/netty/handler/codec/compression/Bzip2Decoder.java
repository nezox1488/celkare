package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2Decoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Bzip2Decoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.compression.Bzip2Decoder$State currentState;
    private final io.netty.handler.codec.compression.Bzip2BitReader reader;
    private io.netty.handler.codec.compression.Bzip2BlockDecompressor blockDecompressor;
    private io.netty.handler.codec.compression.Bzip2HuffmanStageDecoder huffmanStageDecoder;
    private int blockSize;
    private int blockCRC;
    private int streamCRC;

    // ========== МЕТОДЫ ==========

    public Bzip2Decoder() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.handler.codec.compression.Bzip2BitReader.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Decoder$State.INIT, io.netty.handler.codec.compression.Bzip2Decoder.currentState, io.netty.handler.codec.compression.Bzip2Decoder.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 606
        // Строковые константы: "Unexpected stream identifier c...", "block size is invalid", "stream CRC error" и еще 4
        // Числовые константы: 4348520, 100000, 1536581, 3690640, 3227993 и еще 2
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.handler.codec.compression.Bzip2BitReader.setByteBuf, io.netty.handler.codec.compression.Bzip2Decoder$State.ordinal, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readUnsignedMedium и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Decoder.reader, io.netty.handler.codec.compression.Bzip2Decoder$1.$SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State, io.netty.handler.codec.compression.Bzip2Decoder.currentState, io.netty.handler.codec.compression.Bzip2Decoder.blockSize, io.netty.handler.codec.compression.Bzip2Decoder.streamCRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClosed() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2Decoder.currentState, io.netty.handler.codec.compression.Bzip2Decoder$State.EOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
