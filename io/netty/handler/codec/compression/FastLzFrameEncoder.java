package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/FastLzFrameEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FastLzFrameEncoder extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== ПОЛЯ ==========
    private final int level;
    private final java.util.zip.Checksum checksum;

    // ========== МЕТОДЫ ==========

    public FastLzFrameEncoder() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.FastLzFrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastLzFrameEncoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.FastLzFrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastLzFrameEncoder(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.zip.Adler32.<init>, io.netty.handler.codec.compression.FastLzFrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastLzFrameEncoder(int arg0, java.util.zip.Checksum arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "level: %d (expected: %d or %d ..."
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.compression.FastLzFrameEncoder.level, io.netty.handler.codec.compression.FastLzFrameEncoder.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 256
        // Числовые константы: 65535, 4607066
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, java.lang.Math.min, io.netty.buffer.ByteBuf.writerIndex и другие...
        // Доступ к полям: io.netty.handler.codec.compression.FastLzFrameEncoder.checksum, io.netty.handler.codec.compression.FastLzFrameEncoder.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.compression.FastLzFrameEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
