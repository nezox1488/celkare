package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/LzmaFrameEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LzmaFrameEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int MEDIUM_DICTIONARY_SIZE = 65536;
    private static final int MIN_FAST_BYTES = 5;
    private static final int MEDIUM_FAST_BYTES = 32;
    private static final int MAX_FAST_BYTES = 273;
    private static final int DEFAULT_MATCH_FINDER = 1;
    private static final int DEFAULT_LC = 3;
    private static final int DEFAULT_LP = 0;
    private static final int DEFAULT_PB = 2;
    private final lzma.sdk.lzma.Encoder encoder;
    private final byte properties;
    private final int littleEndianDictionarySize;
    private static boolean warningLogged;

    // ========== МЕТОДЫ ==========

    public LzmaFrameEncoder() {
        // Байткод инструкций: 4
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.compression.LzmaFrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LzmaFrameEncoder(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.compression.LzmaFrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LzmaFrameEncoder(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.LzmaFrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LzmaFrameEncoder(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.compression.LzmaFrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LzmaFrameEncoder(int arg0, int arg1, int arg2, int arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 174
        // Строковые константы: "lc: ", " (expected: 0-8)", "lp: " и еще 7
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.compression.LzmaFrameEncoder.warningLogged, io.netty.handler.codec.compression.LzmaFrameEncoder.logger, io.netty.handler.codec.compression.LzmaFrameEncoder.encoder, io.netty.handler.codec.compression.LzmaFrameEncoder.properties, io.netty.handler.codec.compression.LzmaFrameEncoder.littleEndianDictionarySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 67
        // Числовые константы: -1, -1
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufInputStream.<init>, io.netty.buffer.ByteBufOutputStream.<init>, io.netty.buffer.ByteBufOutputStream.writeByte, io.netty.buffer.ByteBufOutputStream.writeInt и другие...
        // Доступ к полям: io.netty.handler.codec.compression.LzmaFrameEncoder.properties, io.netty.handler.codec.compression.LzmaFrameEncoder.littleEndianDictionarySize, io.netty.handler.codec.compression.LzmaFrameEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.compression.LzmaFrameEncoder.maxOutputBufferLength, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.ioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int maxOutputBufferLength(int arg0) {
        // Байткод инструкций: 39
        // Числовые константы: 1.5, 1.2, 1.1, 1.05, 1.02
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.LzmaFrameEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.LzmaFrameEncoder.allocateBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
